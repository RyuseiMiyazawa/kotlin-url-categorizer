fun categorizeUrl(url: String): String = when {
    "youtube.com" in url || "vimeo.com" in url -> "video"
    "docs." in url || url.endsWith(".md") -> "docs"
    else -> "other"
}

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("usage: kotlin-url-categorizer <url>")
        return
    }
    println(categorizeUrl(args[0]))
}
