package es.dam.psp.marvelapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import es.dam.psp.marvelapp.core.cache.AppCacheTTL
import es.dam.psp.marvelapp.core.serialization.GsonJsonSerializer
import es.dam.psp.marvelapp.core.time.LocalAppTime
import es.dam.psp.marvelapp.features.superheroes.data.SuperHeroDataRepository
import es.dam.psp.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import es.dam.psp.marvelapp.features.superheroes.domain.GetSuperHeroesUseCase
import es.dam.psp.marvelapp.features.superheroes.domain.SuperHero
import es.dam.psp.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import es.dam.psp.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(
            GetSuperHeroesUseCase(SuperHeroDataRepository(SuperHeroXmlLocalDataSource(this, GsonJsonSerializer.create<List<SuperHero>>(), AppCacheTTL(this, LocalAppTime())))
                        )
            )

    }
private val superHeroAdapter: SuperHeroAdapter = SuperHeroAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<RecyclerView>(R.id.recycler_view).adapter = superHeroAdapter
        initObserver()
        viewModel.loadSuperHeroes()
    }

    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            bind(uiState)

        }
    }


    private fun bind(uiState: SuperHeroListViewModel.UiState) {
        renderLoading(uiState.isLoading)
        renderErrorUi(uiState.hasError)
        uiState.superHeroes?.let {
            superHeroes ->
            if (superHeroes.isEmpty()){
                emptyList<SuperHero>()
            }else{
                renderListSuperHero(superHeroes)
            }
        }


    }

    private fun renderErrorUi(hasError: Boolean) {
        val errorView = findViewById<ConstraintLayout>(R.id.layout_error)
        if (hasError) {
            errorView.visibility = View.VISIBLE
        } else {
            errorView.visibility = View.GONE
        }
    }
    private fun renderLoading(isLoading: Boolean){
        val layoutLoading = findViewById<ConstraintLayout>(R.id.layout_is_loading)
        if (isLoading){
            layoutLoading.visibility = View.VISIBLE
        }else{
            layoutLoading.visibility = View.GONE

        }
    }
    private fun renderListSuperHero(superHeroes: List<SuperHero>){
        superHeroAdapter.submitList(superHeroes)
    }


}