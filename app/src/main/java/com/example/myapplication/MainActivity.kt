package com.example.mybackpackapp

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.LinearLayoutCompat
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import net.skyscanner.backpack.card.BpkCardView
import net.skyscanner.backpack.text.BpkText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Root ConstraintLayout
        val rootLayout = ConstraintLayout(this).apply {
            id = View.generateViewId()
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        // --- Flight Info Card ---
        val flightCard = createCard("Flight: BA123")
        rootLayout.addView(flightCard)

        // --- Departure Card ---
        val departureCard = createCard("Departure: JFK", "Time: 08:00")
        rootLayout.addView(departureCard)

        // --- Arrival Card ---
        val arrivalCard = createCard("Arrival: LAX", "Time: 11:00")
        rootLayout.addView(arrivalCard)

        // Apply Constraints
        val set = ConstraintSet()
        set.clone(rootLayout)

        set.connect(flightCard.id, ConstraintSet.TOP, rootLayout.id, ConstraintSet.TOP, 32)
        set.connect(flightCard.id, ConstraintSet.START, rootLayout.id, ConstraintSet.START, 16)
        set.connect(flightCard.id, ConstraintSet.END, rootLayout.id, ConstraintSet.END, 16)

        set.connect(departureCard.id, ConstraintSet.TOP, flightCard.id, ConstraintSet.BOTTOM, 32)
        set.connect(departureCard.id, ConstraintSet.START, rootLayout.id, ConstraintSet.START, 16)
        set.connect(departureCard.id, ConstraintSet.END, rootLayout.id, ConstraintSet.END, 16)

        set.connect(arrivalCard.id, ConstraintSet.TOP, departureCard.id, ConstraintSet.BOTTOM, 32)
        set.connect(arrivalCard.id, ConstraintSet.START, rootLayout.id, ConstraintSet.START, 16)
        set.connect(arrivalCard.id, ConstraintSet.END, rootLayout.id, ConstraintSet.END, 16)

        set.applyTo(rootLayout)

        setContentView(rootLayout)
    }

    // Helper function to create a Backpack card with text lines
    private fun createCard(vararg lines: String): BpkCardView {
        val card = BpkCardView(this).apply {
            id = View.generateViewId()
            cornerStyle = BpkCardView.CornerStyle.LARGE
            layoutParams = ConstraintLayout.LayoutParams(
                0,
                ConstraintLayout.LayoutParams.WRAP_CONTENT
            )
            setContentPadding(32, 32, 32, 32)
        }

        val linearLayout = LinearLayoutCompat(this).apply {
            orientation = LinearLayoutCompat.VERTICAL
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        lines.forEachIndexed { index, text ->
            val bpkText = BpkText(this).apply {
                this.text = text
                setTextAppearance(
                    if (index == 0) androidx.appcompat.R.style.TextAppearance_AppCompat_Headline
                    else androidx.appcompat.R.style.TextAppearance_AppCompat_Body1
                )
            }
            linearLayout.addView(bpkText)
        }

        card.addView(linearLayout)
        return card
    }
}