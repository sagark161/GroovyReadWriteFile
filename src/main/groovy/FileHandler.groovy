import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardOpenOption

class FileHandler {

    /**
     * Writes a given string to a file with the .fixed extension.
     *
     * @param fileName The name of the file to write to (without the extension).
     * @param content The string content to write to the file.
     */
    static void writeToFile(String fileName, String content) {
        def filePath = Paths.get("${fileName}.fixed")
        try {
            Files.write(filePath, content.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)
            println "Successfully wrote to file: ${filePath}"
        } catch (IOException e) {
            println "Error writing to file: ${e.message}"
        }
    }

    /**
     * Appends a given string content to a file with the .fixed extension, starting on a new line.
     * If the file does not exist, it will be created and the content will be the first line.
     *
     * @param fileName The name of the file to append to (without the extension).
     * @param content The string content to append to the file.
     */
    static void appendToFile(String fileName, String content) {
        def filePath = Paths.get("${fileName}.fixed")

        // Add a newline character to the content
        def contentToAppend = "\n" + content

        try {
            Files.write(filePath, contentToAppend.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND)
            println "Successfully appended content to file: ${filePath}"
        } catch (IOException e) {
            println "Error appending to file: ${e.message}"
        }
    }

    /**
     * Reads the content of a file with the .fixed extension.
     *
     * @param fileName The name of the file to read from (without the extension).
     * @return The content of the file as a string, or null if an error occurs.
     */
    static List<String> readFromFile(String fileName) {
        def filePath = Paths.get("${fileName}.fixed")
        if (Files.exists(filePath)) {
            try {
                def content = Files.readAllLines(filePath)
                println "Successfully read from file: ${filePath}"
                return content
            } catch (IOException e) {
                println "Error reading from file: ${e.message}"
                return null
            }
        } else {
            println "File not found: ${filePath}"
            return null
        }
    }
}