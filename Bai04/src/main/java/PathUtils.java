//public class PathUtils {
//    public String buildFilePath(String folder, String fileName) {
//        // Cố tình nối chuỗi bằng dấu gạch chéo cứng của Windows (\)
//        return folder + "\\" + fileName;
//    }
//}


import java.nio.file.Paths;

public class PathUtils {
    public String buildFilePath(String folder, String fileName) {
        return Paths.get(folder, fileName).toString();
    }
}