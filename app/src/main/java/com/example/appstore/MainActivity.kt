package com.example.appstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvSections: RecyclerView
    private lateinit var adapter: SectionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvSections = findViewById(R.id.rvSections)
        rvSections.layoutManager = LinearLayoutManager(this)

        val sections = createDummyData()
        adapter = SectionAdapter(sections)
        rvSections.adapter = adapter
    }

    private fun createDummyData(): List<Section> {
        val suggested = Section(
            title = "Suggested for you",
            apps = listOf(
                AppItem("Mech Assemble: Zombie Swarm", "Action · Roguelike", 4.8f),
                AppItem("MU: Hồng Hoả Đao", "Role Playing", 4.8f),
                AppItem("War Inc: Rising", "Strategy", 4.9f)
            )
        )

        val recommended = Section(
            title = "Recommended for you",
            apps = listOf(
                AppItem("Suno", "Music & Audio", 4.6f),
                AppItem("Claude", "Productivity", 4.7f),
                AppItem("DramaBox", "Entertainment", 4.5f)
            )
        )

        val topCharts = Section(
            title = "Top charts",
            apps = listOf(
                AppItem("Game A", "Action", 4.3f),
                AppItem("Game B", "Casual", 4.2f),
                AppItem("Game C", "Puzzle", 4.7f)
            )
        )

        return listOf(suggested, recommended, topCharts)
    }
}