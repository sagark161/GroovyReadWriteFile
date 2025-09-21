static void main(String[] args) {
    println "Hello, World!"

    // --- Example Usage ---
    def myContent = "abcdefghij            1234567890       abcdefghij"
    def myFileName = "testfile"

// 1. Write the string to a file
    FileHandler.appendToFile(myFileName, myContent)

// 2. Read the content back from the file
    def readContent = FileHandler.readFromFile(myFileName)

// 3. Print the read content to the console
    if (readContent != null) {
        println "\nContent read from file:\n"
        for (line in readContent) {
            println line
        }
    }
}