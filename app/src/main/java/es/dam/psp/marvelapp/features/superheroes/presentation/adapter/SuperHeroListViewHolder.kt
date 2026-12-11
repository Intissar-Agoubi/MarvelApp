package es.dam.psp.marvelapp.features.superheroes.presentation.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import es.dam.psp.marvelapp.R
import es.dam.psp.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroListViewHolder(private val view: View) : RecyclerView.ViewHolder(view) {
    fun bind(superHero: SuperHero) {
        val layoutItem = view.findViewById<ConstraintLayout>(R.id.superhero_layout_item)
        layoutItem.findViewById<TextView>(R.id.superhero_name).text = superHero.name
        layoutItem.findViewById<TextView>(R.id.superhero_slug).text = superHero.slug
        layoutItem.findViewById<ImageView>(R.id.superhero_image).load(superHero.urlImage)

    }
}