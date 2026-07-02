package com.amr3d.alaseketna

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment

class DrivingFragment : Fragment(R.layout.fragment_driving) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val postButton = view.findViewById<View>(R.id.post_route_btn)
        postButton.setOnClickListener {
            // TODO: wire up to the route-posting backend call.
            Toast.makeText(requireContext(), R.string.driving_post_route, Toast.LENGTH_SHORT).show()
        }
    }
}
