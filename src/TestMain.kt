fun main() {
    check(categorizeUrl("https://youtube.com/watch?v=1") == "video")
    check(categorizeUrl("https://docs.example.com/guide") == "docs")
    check(categorizeUrl("https://example.com") == "other")
    println("OK")
}
