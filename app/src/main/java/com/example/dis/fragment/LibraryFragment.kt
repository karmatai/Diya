import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dis.R
import com.example.dis.adapter.LibraryAdapter
import com.example.dis.adapter.LibraryBook



class LibraryFragment : Fragment(R.layout.fragment_library) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // Top Picks
        val topPicks = listOf(
            LibraryBook(
                R.drawable.catcher_cover,
                "Catcher in the Rye",
                "J.D. Salinger",
                4.0f,
                "J.D. Salinger was an American writer, best known for his 1951 novel. He published several short stories in Story magazine.",
                "The Catcher in the Rye is a novel by J.D. Salinger, published in serial form in 1945–1946 and as a novel in 1951. It's often read by adolescents for its theme of angst, alienation and critique."
            ),
            LibraryBook(
                R.drawable.roald_dal_cover,
                "Someone Like You",
                "Roald Dahl",
                4.3f,
                "Roald Dahl was a British author famous for his unique stories, including 'Charlie and the Chocolate Factory' and 'Matilda'.",
                "Someone Like You is a collection of short stories by Roald Dahl, showcasing his dark humour and surprise endings."
            )
        )

        val newArrivals = listOf(
            LibraryBook(
                R.drawable.picoult_cover,
                "My Sister's Keeper",
                "Jodi Picoult",
                4.1f,
                "Jodi Picoult is an American author known for tackling complex issues and emotional family drama.",
                "My Sister's Keeper follows the story of a young girl who sues her parents for medical emancipation when she learns she's been conceived as a bone marrow match for her sister."
            ),
            LibraryBook(
                R.drawable.dickens_cover,
                "Great Expectations",
                "Charles Dickens",
                4.5f,
                "Charles Dickens was an English writer and social critic, famous for classics such as 'Oliver Twist' and 'David Copperfield'.",
                "Great Expectations is the coming-of-age story of Pip, an orphan whose life is dramatically changed by a mysterious benefactor."
            )
        )

        val fictionForYou = listOf(
            LibraryBook(
                R.drawable.dickens_cover,
                "Great Expectations",
                "Charles Dickens",
                4.5f,
                "Charles Dickens was an English writer and social critic, famous for classics such as 'Oliver Twist' and 'David Copperfield'.",
                "Great Expectations is the coming-of-age story of Pip, an orphan whose life is dramatically changed by a mysterious benefactor."
            ),
            LibraryBook(
                R.drawable.picoult_cover,
                "My Sister's Keeper",
                "Jodi Picoult",
                4.1f,
                "Jodi Picoult is an American author known for tackling complex issues and emotional family drama.",
                "My Sister's Keeper follows the story of a young girl who sues her parents for medical emancipation when she learns she's been conceived as a bone marrow match for her sister."
            )
        )

        val topRecycler = view.findViewById<RecyclerView>(R.id.top_picks_recycler)
        topRecycler.layoutManager = GridLayoutManager(context, 2)
        topRecycler.adapter = LibraryAdapter(topPicks)


        val newRecycler = view.findViewById<RecyclerView>(R.id.new_arrivals_recycler)
        newRecycler.layoutManager = GridLayoutManager(context, 2)
        newRecycler.adapter = LibraryAdapter(newArrivals)


        val fictionRecycler = view.findViewById<RecyclerView>(R.id.fiction_for_you_recycler)
        fictionRecycler.layoutManager = GridLayoutManager(context, 2)
        fictionRecycler.adapter = LibraryAdapter(fictionForYou)
    }
}

