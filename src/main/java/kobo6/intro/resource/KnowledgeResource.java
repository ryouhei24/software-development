package kobo6.intro.resource;
import io.smallrye.mutiny.Uni;
import kobo6.intro.model.Knowledge;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import jakarta.ws.rs.*;
import io.vertx.mutiny.mysqlclient.MySQLPool;
import io.vertx.mutiny.sqlclient.Tuple;
import jakarta.inject.Inject;
@Path("/kobo6/knowledge")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class KnowledgeResource {
    @Inject
    MySQLPool client;
    @GET
    @Path("all")
    public Uni<List<Knowledge>> findAll(){
        return Knowledge.listAll();
    }

    @POST
    public Uni<Response> create(Knowledge knowledge) {
        return knowledge.persist()
                .call(knowledge::flush)
                .onItem().transform(id -> URI.create("/" + id))
                .onItem().transform(uri -> Response.created(uri).build());
    }

    @PUT
    @Path("{id}")
    public Uni<Response> edit(@PathParam("id") Long id, Knowledge knowledge) {
        String query = "UPDATE knowledge SET title = ?, description = ?, update_at = ? WHERE id = ?";
        return client.preparedQuery(query)
                .execute(Tuple.of(knowledge.title, knowledge.description, knowledge.update_at, id))
                .onItem()
                .transform(status -> Response.ok().build());
    }

    @DELETE
    @Path("{id}")
    public Uni<Response> delete(Long id) {
        return Knowledge.delete("id", id)
                .onItem().transform(deleted -> deleted > 0 ? Response.Status.NO_CONTENT :Response.Status.NOT_FOUND)
                .onItem().transform(status -> Response.status(status).build());
    }
}