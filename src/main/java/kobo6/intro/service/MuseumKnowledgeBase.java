// MuseumKnowledgeBase.java - 博物館の知識ベース
package com.museum.service;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class MuseumKnowledgeBase {

    private final Map<String, String> exhibits = Map.of(
            "縄文土器", "縄文時代（約14,000年前〜2,300年前）に作られた土器です。特徴的な縄目模様があり、煮炊きや貯蔵に使用されていました。大型の土器は集団での調理に使われ、当時の共同体生活を物語っています。",
            "弥生土器", "弥生時代（約2,300年前〜1,800年前）の土器で、縄文土器より薄く硬いのが特徴です。稲作の普及とともに発達し、実用性を重視した形状になりました。",
            "銅鐸", "弥生時代の青銅製の鐘で、祭祀に使用されたと考えられています。農耕儀礼や共同体の結束を示すシンボルとして重要な役割を果たしていました。",
            "土偶", "縄文時代の人形で、女性をかたどったものが多く発見されています。出産や豊穣を願う祭祀用具と考えられ、縄文人の精神世界を知る重要な資料です。",
            "石器", "旧石器時代から新石器時代にかけて使用された道具です。狩猟、採集、加工など様々な用途に使われ、人類の技術進歩を示しています。"
    );

    public String getExhibitInfo(String exhibitName) {
        return exhibits.getOrDefault(exhibitName, null);
    }

    public String getAllExhibitsContext() {
        StringBuilder context = new StringBuilder();
        context.append("博物館の展示物情報:\n");
        exhibits.forEach((name, description) ->
                context.append("- ").append(name).append(": ").append(description).append("\n"));
        return context.toString();
    }

    public List<String> getExhibitNames() {
        return List.copyOf(exhibits.keySet());
    }
}
