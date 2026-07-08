import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.util.Arrays;
import java.util.List;

public class PostConverter {

    // Inner classes data structure ke liye
    public static class Comment {
        public String user;
        public String text;

        public Comment(String user, String text) {
            this.user = user;
            this.text = text;
        }
    }

    public static class Post {
        public String user;
        public String post_content;
        public String timestamp;
        public int likes_count;
        public List<String> liked_by;
        public List<String> tags;
        public List<Comment> comments;

        public Post(String user, String post_content, String timestamp, int likes_count, 
                    List<String> liked_by, List<String> tags, List<Comment> comments) {
            this.user = user;
            this.post_content = post_content;
            this.timestamp = timestamp;
            this.likes_count = likes_count;
            this.liked_by = liked_by;
            this.tags = tags;
            this.comments = comments;
        }
    }

    public static void main(String[] args) {
        try {
            // Data initialize karna
            Comment c1 = new Comment("Bob", "Great work!");
            Comment c2 = new Comment("Charlie", "Congratulations!");
            Comment c3 = new Comment("Diana", "Well done, Alice!");

            Post alicePost = new Post(
                "Alice", 
                "Just finished my Java project!", 
                "2024-01-20T15:45:00", 
                15, 
                Arrays.asList("Bob", "Charlie", "Diana"), 
                Arrays.asList("programming", "java"), 
                Arrays.asList(c1, c2, c3)
            );

            List<Post> posts = Arrays.asList(alicePost);

            // 1. JSON Output
            ObjectMapper jsonMapper = new ObjectMapper();
            String jsonOutput = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(posts);
            System.out.println("--- JSON Output ---");
            System.out.println(jsonOutput);

            // 2. XML Output
            XmlMapper xmlMapper = new XmlMapper();
            String xmlOutput = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(posts);
            System.out.println("\n--- XML Output ---");
            System.out.println(xmlOutput);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
