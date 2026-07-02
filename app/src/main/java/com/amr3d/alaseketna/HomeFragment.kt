package com.amr3d.alaseketna

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout

class HomeFragment : Fragment(R.layout.fragment_home) {

    // Sample/demo data — replace with live data from the backend.
    private val peopleRoutes = listOf(
        RouteItem("أحمد", "المعادي → التجمع الخامس", "مقعدين متاحين", "15 ج.م", isPackage = false),
        RouteItem("سارة", "مدينة نصر → وسط البلد", "مقعد واحد متاح", "10 ج.م", isPackage = false),
        RouteItem("محمود", "الشيخ زايد → المهندسين", "3 مقاعد متاحة", "20 ج.م", isPackage = false)
    )

    private val packageRoutes = listOf(
        RouteItem("منى", "مصر الجديدة → مدينتي", "مساحة لطرد صغير", "8 ج.م", isPackage = true),
        RouteItem("كريم", "الدقي → 6 أكتوبر", "مساحة لمستندات", "12 ج.م", isPackage = true)
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.feed_recycler)
        val tabs = view.findViewById<TabLayout>(R.id.feed_tabs)

        recycler.layoutManager = LinearLayoutManager(requireContext())
        val adapter = RouteFeedAdapter(peopleRoutes)
        recycler.adapter = adapter

        tabs.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                adapter.submitList(if (tab.position == 0) peopleRoutes else packageRoutes)
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }
}
