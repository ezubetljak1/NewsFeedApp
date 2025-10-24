package etf.ri.rma.newsfeedapp.data
import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> {
        val newsItems = listOf(
            NewsItem(
                uuid = "591519b8-929f-4018-9895-d9d767cc7ef9",
                title = "Federal politics live: Barnaby Joyce blames 'personalities, politics' for reason why he was dumped from Nationals frontbench",
                snippet = "Barnaby Joyce has questioned if his role in getting the Coalition back together was the reason behind his dumping from shadow cabinet.\n\nHe will now sit on the b...",
                imageUrl = "https://live-production.wcms.abc-cdn.net.au/c8a7407a7cb831e2d23df21a859f2ae8?impolicy=wcms_watermark_news&cropH=2813&cropW=5000&xPos=0&yPos=260&width=862&height=485&imformat=generic",
                publishedDate = "28-05-2025",
                category = "politics",
                source = "abc.net.au"
            ),
            NewsItem(
                uuid = "ae841750-28d0-4152-a9dd-a2ddbfcbe427",
                title = "Doug Ford blinks on Bill 5, under fire from First Nations",
                snippet = "Introduced by Premier Doug Ford’s government, the bill aims to fast-track development by stripping away key safeguards — but for First Nations communities, ...",
                imageUrl = "https://www.nationalobserver.com/sites/default/files/img/2025/05/28/img_4317_0.JPG",
                category = "politics",
                source = "nationalobserver.com",
                publishedDate = "28-05-2025"
            ),
            NewsItem(
                uuid =  "33d10b24-eff2-43ef-b2e9-d2f94af85f58",
                title =  "West Virginia governor implements policy changes in embattled foster care system",
                snippet = "West Virginia's governor says his administration will improve transparency and policies within the state’s embattled foster care system\n\nCHARLESTON, W.Va. -- ...",
                imageUrl = "https://i.abcnewsfe.com/a/e98c5540-7671-4568-835d-b2710c1179f5/wirestory_6372bbd1b49b43bf321819bcf25e76ca_16x9.jpg?w=1600",
                source = "abcnews.go.com",
                publishedDate = "28-05-2025",
                category = "politics"
            ),
            NewsItem(
                uuid =  "51f3189e-6538-4c56-84a7-da41aa7787db",
                title = "How a dogged researcher tracked down the original Sentimental Bloke – and found a different man to C.J. Dennis’s loveable larrikin",
                snippet = "When C.J. Dennis’s verse novel The Songs of a Sentimental Bloke was launched in 1915, it went off “like a packet of firecrackers”, as the book’s illustr...",
                imageUrl = "https://images.theconversation.com/files/670121/original/file-20250525-56-pdhchk.png?ixlib=rb-4.1.0&rect=0%2C0%2C4000%2C2000&q=45&auto=format&w=1356&h=668&fit=crop",
                publishedDate = "28-05-2025",
                source = "theconversation.com",
                category = "politics"
            ),
            NewsItem(
                uuid = "dc3bb096-bcd4-484d-bb4d-1d7efa8ededb",
                title = "Police given more time to question Liverpool parade suspect",
                snippet =  "Merseyside Police have been granted more time to question the suspect who allegedly drove into a crowd of Liverpool fans during the team's Premier League victor...",
                imageUrl = "https://a.espncdn.com/combiner/i?img=%2Fphoto%2F2025%2F0528%2Fr1499431_1296x729_16%2D9.jpg",
                publishedDate = "28-05-2025",
                source = "espn.co.uk",
                category = "sports"
            ),
            NewsItem(
                uuid = "cec84ec7-85a4-4c49-b707-fd46bd2e739e",
                title = "Rangers activate Corey Seager off IL ahead of game vs. Blue Jays",
                snippet = "ARLINGTON, Texas — Two-time World Series MVP shortstop Corey Seager was reinstated by the Texas Rangers on Wednesday after his second stint on the injured lis...",
                imageUrl = "https://www.sportsnet.ca/wp-content/uploads/2024/06/Texas-Rangers-Corey-Seager.jpg",
                publishedDate = "28-05-2025",
                category = "sports",
                source = "sportsnet.ca"
            ),
            NewsItem(
                uuid = "05ce5f7d-49a9-492a-a549-69d3cea76f86",
                title = "Chelsea, Real Betis fans clash before Conference League final",
                snippet = "Fans of Chelsea and Real Betis have clashed ahead of Wednesday's Conference League final in Polish host city Wroclaw, authorities said, warning they would clamp...",
                imageUrl = "https://a2.espncdn.com/combiner/i?img=%2Fphoto%2F2025%2F0528%2Fr1499474_2_1296x729_16%2D9.jpg",
                publishedDate = "28-05-2025",
                source = "espn.co.uk",
                category = "sports"
            ),
            NewsItem(
                uuid = "4dea25ca-8c83-46a2-b7b9-580636ff932c",
                title = "At least 150 killed after heavy flooding in Nigeria",
                snippet = "Torrents of water that barrelled through a market town in Nigeria’s north-central state of Niger this week have now killed at least 151 people, officials said...",
                imageUrl = "https://e3.365dm.com/25/05/1600x900/skynews-nigeria-flooding-niger_6931918.jpg?20250531134759",
                publishedDate = "31-05-2025",
                source = "news.sky.com",
                category = "science"
            ),
            NewsItem(
                uuid = "b5bc8752-9b81-42e7-aa1b-b1d0e4e77082",
                title = "Can science revive dead rhinos? The answer may shock you",
                snippet =  "Source: Wikipedia\n\nA new discovery of rhino revival from dead to new life\n\nRhino’s revival discovery: a significant step to development\n\n\n\nExpert’s efforts ...",
                imageUrl = "https://static.toiimg.com/thumb/msid-121533329,width-1070,height-580,imgsize-123136,resizemode-75,overlay-toi_sw,pt-32,y_pad-40/photo.jpg",
                publishedDate = "31-05-2025",
                category = "science",
                source = "timesofindia.indiatimes.com"
            ),
            NewsItem(
                uuid = "358d85a1-fceb-416a-b880-68050153e6f5",
                title = "Beyond space station: Shukla’s on-ground research aims for habitats on Mars",
                snippet = "Shukla at an IISc lab\n\nBENGALURU: As Group Captain Shubhanshu Shukla prepares for his historic flight to the International Space Station (ISS) aboard Axiom-4 Mi...",
                imageUrl = "https://static.toiimg.com/thumb/msid-121530116,width-1070,height-580,imgsize-35272,resizemode-75,overlay-toi_sw,pt-32,y_pad-40/photo.jpg",
                publishedDate = "31-05-2025",
                source =  "timesofindia.indiatimes.com",
                category = "tech"
            ),
            NewsItem(
                uuid = "aa36c719-19dc-45f4-88f3-1d25ce7f5038",
                title = "Pentagon urges Asian allies to counter China with stronger defence budgets",
                snippet = "HQ\n\nThe latest news on the United States and China . United States Defense Secretary Pete Hegseth used his debut at the Shangri-La Dialogue on Saturday to call ...",
                imageUrl = "https://www.gamereactor.eu/media/72/pentagonurgesasian_4567263b.jpg",
                publishedDate = "31-05-2025",
                source = "gamereactor.eu",
                category = "tech"
            ),
            NewsItem(
                uuid = "ec4108c3-fa25-4ad0-a4e4-d5e7cf5a0619",
                title = "Trump targets global rivals with new metal tariffs",
                snippet = "HQ\n\nThe latest news on the United States . United States President Trump has announced on Friday that tariffs on foreign steel and aluminum will be raised to tw...",
                imageUrl = "https://www.gamereactor.eu/media/72/trumptargetsglobal_4567243b.jpg",
                source = "gamereactor.eu",
                publishedDate = "31-05-2025",
                category = "tech"
            )
        )
        return newsItems
    }
}