import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PathUtilsTest {

    @Test
    public void testBuildFilePath() {
        PathUtils utils = new PathUtils();

        // Chuẩn đầu ra mong muốn: Dấu phân cách thư mục sẽ linh hoạt theo hệ điều hành đang chạy
        String expectedPath = "docs" + File.separator + "readme.txt";

        String actualPath = utils.buildFilePath("docs", "readme.txt");

        assertEquals(expectedPath, actualPath, "Đường dẫn file bị sai định dạng trên hệ điều hành này!");
    }
}