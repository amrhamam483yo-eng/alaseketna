package com.amr3d.alaseketna

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RouteFeedAdapter(private var items: List<RouteItem>) :
    RecyclerView.Adapter<RouteFeedAdapter.RouteViewHolder>() {

    class RouteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val typeIcon: ImageView = view.findViewById(R.id.card_type_icon)
        val name: TextView = view.findViewById(R.id.card_name)
        val route: TextView = view.findViewById(R.id.card_route)
        val capacity: TextView = view.findViewById(R.id.card_capacity)
        val cost: TextView = view.findViewById(R.id.card_cost)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RouteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_route_card, parent, false)
        return RouteViewHolder(view)
    }

    override fun onBindViewHolder(holder: RouteViewHolder, position: Int) {
        val item = items[position]
        holder.name.text = item.providerName
        holder.route.text = item.routeText
        holder.capacity.text = item.capacityText
        holder.cost.text = item.costShareText
        holder.typeIcon.setImageResource(
            if (item.isPackage) R.drawable.ic_package_small else R.drawable.ic_person_small
        )
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newItems: List<RouteItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
