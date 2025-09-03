package kobo6.intro.model;
import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.sql.Timestamp;
@Entity
@Table(name = "knowledge")
public class Knowledge extends PanacheEntityBase {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    public Long id;
    public String title;
    public String description;
    @Column(name = "create_at")
    public Timestamp create_at;
    @Column(name = "update_at")
    public Timestamp update_at;
}