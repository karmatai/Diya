package com.example.dis.repository

import com.example.dis.api.RetrofitClient
import com.example.dis.model.FeedPost
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.collections.listOf

object EssayRepository {
    // Function to fetch essays from API and combine with mocks
    suspend fun getCombinedEssays(apiKey: String): List<FeedPost.Essay> = withContext(Dispatchers.IO) {
        val mockPosts = getMockEssays()
        val apiPosts = try {
            val response = RetrofitClient.apiService.getHeadlines(
                country = "us",
                pageSize = 5,
                apiKey = apiKey
            )
            response.articles.map {
                FeedPost.Essay(
                    title = it.title ?: "",
                    contentSlides = listOf(it.content ?: ""),
                    author = it.author ?: "Unknown",
                    flair = "News",
                    referenceUrl = it.url,
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
        return@withContext mockPosts + apiPosts
    }

    // Mock essays—ideally, this could be improved or moved to a separate JSON file or database
    fun getMockEssays(): List<FeedPost.Essay> {
        return listOf(
            // (copy the essays from your existing fragments here
                FeedPost.Essay(
                    title = "Voyage Across the Monsoon",
                    contentSlides = listOf(
                        "Before the rains arrived, Ravi and his father spent weeks preparing their small fishing boat for a journey no one in their coastal village dared attempt. The sea was unpredictable in June, and elders told tales of immense waves swallowing entire fleets.",
                        "Packed with dried mango slices and jars of sweet tea, Ravi set out at dawn. The air was heavy with mist, and portside lanterns blinked in the gloom. Seagulls screamed from the rocks, circling overhead like guardians or omens.",
                        "Hours into the voyage, monsoon clouds gathered. The water turned from sapphire to a shifting slate, and lightning forked across the sky. Ravi steadied the rudder, remembering stories of his grandfather’s legendary catch during a thunderstorm.",
                        "At the height of the storm, a prize appeared—a school of shimmering pomfret swam past the boat, their silver scales catching every fleeting ray of light. Ravi cast his net, hands trembling, knowing each catch would feed his family for days.",
                        "When the rain softened, a rainbow arched over the flooded mangroves. In the stillness, Ravi noticed a message carved into the boat’s side, left by his father: 'Fortune belongs to the brave.'",
                        "Returning home, Ravi found the village believing he’d been lost. Instead, he shared tales of rainbows, bold catches, and the secret message—a story that generations would retell every monsoon."
                    ),
                    author = "Kavita Deshmukh",
                    flair = "Adventure",
                    referenceUrl = "https://example.com/monsoon-voyage",
                ),
        FeedPost.Essay(
            title = "The Last Lantern of Old Town",
            contentSlides = listOf(
                "In a forgotten corner of Old Town, a single lantern burned long after midnight. The townsfolk claimed it was haunted, but Mira, driven by curiosity, decided to unravel the truth. She wandered past shadowed alleys and silent windows, only to find an old man, humming tunes from his youth, lighting the lantern to guide lost souls home. That night, Mira learned that some mysteries shine brightest in the simplest of acts.",
                "Every evening henceforth, Mira joined him, and the stories of the lantern grew. Years later, Old Town thrived on its tales, and the lantern became a beacon of hope—not superstition."
            ),
            author = "Priya Sharma",
            flair = "Story",
            referenceUrl = "https://example.com/last-lantern"
        ),
        FeedPost.Essay(
            title = "Why Morning Walks Boost Productivity",
            contentSlides = listOf(
                "Scientific research now confirms what many early risers have experienced: morning walks can significantly increase cognitive performance and mood throughout the day. The brisk activity kickstarts endorphin production, leading to heightened alertness and improved memory retention.",
                "Additionally, regular morning walks foster creative thinking, helping both professionals and students solve problems more efficiently. As schedules grow busier, even 15 minutes outside can make a measurable difference."
            ),
            author = "Arjun Patel",
            flair = "Article",
            referenceUrl = "https://example.com/morning-walk-productivity"
        ),
        FeedPost.Essay(
            title = "Local Startup Develops Waterless Car Wash",
            contentSlides = listOf(
                "EcoClean, a local technology startup, announced this morning its new waterless car wash system, which promises to save over 10,000 liters of water per vehicle annually if widely adopted. The company demonstrated its formula using bio-based cleaning agents that leave cars spotless and protect paint finishes.",
                "City officials hailed the innovation, urging residents to embrace sustainable choices. EcoClean hopes to roll out the service in more neighborhoods by next quarter."
            ),
            author = "Rajeev Kumar",
            flair = "News",
            referenceUrl = "https://example.com/eco-clean-waterless"
        ),FeedPost.Essay(
        title = "Surviving the Winter Blackout: How Residents Adapted",
        contentSlides = listOf(
            "At midnight, the power went out across the northern suburbs, leaving thousands without heat. Sara, a mother of two, set up camp in her living room using flashlights and sleeping bags. Her children roasted marshmallows on a candle while neighbors shared food and stories.",
            "By morning, a local store opened its doors to anyone needing shelter, offering both warmth and companionship. The blackout lasted over 36 hours, but the community emerged stronger, with volunteers signing up to ensure every home was prepared for the next emergency."
        ),
        author = "Jaspreet Singh",
        flair = "News",
        referenceUrl = "https://example.com/winter-blackout"
        ),

        FeedPost.Essay(
            title = "A Chef’s Journey Through Tastes and Traditions",
            contentSlides = listOf(
                "Chef Antoine spent his twenties traveling the globe, trading recipes for friendships. In Peru, he learned the secret to perfect ceviche from an elderly fisherman on the pier. Each stop introduced him to flavors both strange and familiar.",
                "His Paris restaurant now fuses a dozen culinary traditions each month, with food festivals celebrating stories behind every dish. Antoine believes that sharing a meal brings strangers closer than any language could."
            ),
            author = "Riya Banerjee",
            flair = "Story",
            referenceUrl = "https://example.com/chef-tastes"
        ),

        FeedPost.Essay(
            title = "The Lost Library Under the Lake",
            contentSlides = listOf(
                "Legends spoke of a library built centuries ago, now submerged beneath Crystal Lake. Divers recently discovered walls of engraved stone and shelves full of waterlogged manuscripts. Local historian Dr. Navarro thinks the site might predate the oldest city records.",
                "Plans are underway for an underwater museum, preserving relics once thought lost to time. Scholars hope these books will unlock secrets about ancient trade, migration, and forgotten languages."
            ),
            author = "Kabir Mehra",
            flair = "Article",
            referenceUrl = "https://example.com/lost-library"
        ),FeedPost.Essay(
        title = "The Midnight Delivery: A Cyclist’s Tale",
        contentSlides = listOf(
            "Amid the city’s labyrinth of tangled alleys, Jay pedaled his bicycle swiftly to deliver a mysterious blue envelope. The midnight wind was sharp and the moon rose with a wary glow.",
            "Jay dodged barking dogs, crossed a bridge lit by lanterns, and finally reached the door of an old woman named Mrs. Martin. She invited him in for ginger tea and revealed the envelope contained a letter from her long-lost brother.",
            "The journey changed Jay’s outlook on city nights—he’d discovered stories waited for those willing to ride through darkness with hope."
        ),
        author = "Ananya Choudhury",
        flair = "Story",
        referenceUrl = "https://example.com/midnight-cyclist"
        ),

        FeedPost.Essay(
            title = "Robotics in Farming: The New Revolution",
            contentSlides = listOf(
                "This spring, fields outside Pune were dotted with small autonomous robots planting rice and wheat. Local farmer Ravi observed that his yield increased by fifteen percent following the robots’ precise water and fertilizer delivery.",
                "However, some villagers worried about jobs and tradition, debating late into the night in the communal tea house. Scientists claim the technology will eventually benefit both economy and environment.",
                "The debate continues—can innovation and heritage truly coexist in rural India?"
            ),
            author = "Deepak Sharma",
            flair = "News",
            referenceUrl = "https://example.com/robotic-farming"
        ),

        FeedPost.Essay(
            title = "The Bakery That Never Sleeps",
            contentSlides = listOf(
                "Julien’s bakery opens its doors at 3 a.m., filling the sleepy town with the scent of sourdough and cardamom. Local musicians come to play jazz, and night-shift workers gather for coffee and pastries.",
                "One rainy morning, a painter named Elise traded her latest canvas for a week’s worth of cinnamon buns, inspiring other patrons to barter their art for treats.",
                "By sunrise, the bakery was a hub of creation and comfort, proving that creativity thrives where warmth and bread are shared."
            ),
            author = "Farzana Khatun",
            flair = "Article",
            referenceUrl = "https://example.com/bakery-night"
        ),FeedPost.Essay(
        title = "Beneath Neon Skies: The Night Markets of Mumbai",
        contentSlides = listOf(
            "As dusk falls, neon lights flicker on in Matunga’s labyrinthine night market. Anjali weaves through crowds, drawn by the calls of merchants selling mango lassi, antique radios, and embroidered saris.",
            "The air pulses with Hindi pop, laughter, and debates about cricket scores. In one corner, tarot readers promise fortune beneath paper lanterns, while a group of students jam on rusty guitars in an alley.",
            "Anjali spots a mural of a blue tiger—rumored to grant courage to any who touch its tail. Leaving the market, she wonders whether the city’s dreams are stitched into every sari sold after midnight."
        ),
        author = "Kumar Vishal",
        flair = "Culture",
        referenceUrl = "https://example.com/mumbai-neon"
        ),

        FeedPost.Essay(
            title = "Echoes Beyond The Glacier",
            contentSlides = listOf(
                "Climbers from three continents gathered at the foot of Auli Glacier, each hoping to reach the uncharted summit. Amrita, a scientist, wished to study ancient ice layers rumored to hold secrets about climate change.",
                "Early morning, the glacier glowed blue under northern lights. Old legends spoke of lost explorers, their gear now embedded like fossils in the ice.",
                "On the final ascent, Amrita’s team uncovered a frozen journal—its pages scattered with poems and coordinates—proving tales held more truth than anyone dreamed."
            ),
            author = "Tanvi Rao",
            flair = "Adventure",
            referenceUrl = "https://example.com/glacier-echoes"
        )
        )
    }

}
