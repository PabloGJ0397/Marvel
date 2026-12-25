package edu.pablogj0397.marvelapp

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import edu.pablogj0397.marvelapp.core.cache.AppCacheTTL
import edu.pablogj0397.marvelapp.core.serialization.GsonJsonSerializer
import edu.pablogj0397.marvelapp.core.time.LocalAppTime
import edu.pablogj0397.marvelapp.features.superheroes.data.SuperheroDataRepository
import edu.pablogj0397.marvelapp.features.superheroes.data.local.xml.SuperheroXmlLocalDataSource
import edu.pablogj0397.marvelapp.features.superheroes.data.remote.mock.SuperHeroMockRemoteDataSource
import edu.pablogj0397.marvelapp.features.superheroes.domain.GetSuperHeroUseCase
import edu.pablogj0397.marvelapp.features.superheroes.domain.SuperHero
import edu.pablogj0397.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.pablogj0397.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(
            GetSuperHeroUseCase(
                SuperheroDataRepository(
                    SuperheroXmlLocalDataSource(
                        this,
                        GsonJsonSerializer.create(),
                        AppCacheTTL(
                            this,
                            LocalAppTime()
                        )
                    ),
                    SuperHeroMockRemoteDataSource()
                )
            )
        )

    }
    private val superHeroAdapter = SuperHeroAdapter()
    private lateinit var  rvSuperheroes: RecyclerView



    /**
     * Ciclo de vida: Paso 1 OnCreate
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d("MainActivity", "OnCreate")
        initView()
        initObserver()

        viewModel.loadSuperHeroes()
    }

    private fun initView(){
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        rvSuperheroes = findViewById<RecyclerView>(R.id.superhero_list)
        rvSuperheroes.layoutManager = LinearLayoutManager(this)
        rvSuperheroes.adapter = superHeroAdapter

    }

    private fun initObserver(){
        viewModel.uiState.observe(this){ uiState ->
            bind(uiState)
        }
    }

    /**
     * Se recoge la informacion del viewModel
     */
    private fun bind(uiState: SuperHeroListViewModel.UiState){
        /** Comprobar los estados de la vista **/
        renderLoading(uiState.isLoading)

        renderError(uiState.hasError)

        uiState.superHeroes?.let{ superHeroes ->
            if (superHeroes.isEmpty()){
                renderEmptySuperheroList()
            } else {
              renderSuperheroList(superHeroes)
            }
        }
    }

    private fun renderLoading(isLoading: Boolean){
       val loadingView =  findViewById<ProgressBar>(R.id.loading)
        loadingView.isVisible = isLoading
    }
    private fun renderError(hasError: Boolean){}
    private fun renderEmptySuperheroList(){}
    private fun renderSuperheroList(superheroes: List<SuperHero>){
        this.superHeroAdapter.submitList(superheroes)
    }

}