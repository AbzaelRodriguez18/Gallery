package com.example.gallery

import android.os.Bundle
import android.view.*
import android.widget.FrameLayout
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private var actionMode: ActionMode? = null
    private var selectedPosition: Int = -1

    private val actionModeCallback = object : ActionMode.Callback {
        override fun onCreateActionMode(mode: ActionMode?, menu: Menu?): Boolean {
            mode?.menuInflater?.inflate(R.menu.menu_action_mode, menu)
            mode?.title = "Options"
            return true
        }

        override fun onPrepareActionMode(mode: ActionMode?, menu: Menu?) = false

        override fun onActionItemClicked(mode: ActionMode?, item: MenuItem?): Boolean {
            when (item?.itemId) {
                R.id.action_edit -> {
                    // acción editar
                }
                R.id.action_delete -> {
                    // acción eliminar
                }
                R.id.action_share -> {
                    // acción compartir
                }
            }
            mode?.finish() // Cierra el ActionMode
            return true
        }

        override fun onDestroyActionMode(mode: ActionMode?) {
            actionMode = null
            selectedPosition = -1
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawer_layout)
        val navigationView: NavigationView = findViewById(R.id.nav_view)
        val contenedor = findViewById<FrameLayout>(R.id.fragment)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        Galeria(contenedor)

        navigationView.setNavigationItemSelectedListener { item ->
            contenedor.removeAllViews()
            when (item.itemId) {
                R.id.nav_gallery -> Galeria(contenedor)
                R.id.nav_home -> layoutInflater.inflate(R.layout.home, contenedor, true)
                R.id.nav_Slideshow -> layoutInflater.inflate(R.layout.slideshow, contenedor, true)
            }
            drawerLayout.closeDrawers()
            true
        }
    }

    private fun Galeria(contenedor: FrameLayout) {
        layoutInflater.inflate(R.layout.gallery, contenedor, true)
        val recyclerView = contenedor.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val cards = listOf(
            CardItem(R.drawable.image1, "Card 1"),
            CardItem(R.drawable.image2, "Card 2"),
            CardItem(R.drawable.image3, "Card 3"),
            CardItem(R.drawable.image4, "Card 4"),
            CardItem(R.drawable.image5, "Card 5"),
            CardItem(R.drawable.image6, "Card 6"),
            CardItem(R.drawable.image7, "Card 7"),
            CardItem(R.drawable.image8, "Card 8"),
            CardItem(R.drawable.image9, "Card 9")
        )

        val adapter = CardAdapter(cards, object : CardAdapter.OnItemClickListener {
            override fun onItemClick(position: Int) {
                // clic normal
            }

            override fun onItemLongClick(view: View, position: Int) {
                if (actionMode == null) {
                    selectedPosition = position
                    actionMode = startSupportActionMode(actionModeCallback)
                    view.isSelected = true
                }
            }
        })

        recyclerView.adapter = adapter
        supportActionBar?.title = "Gallery"
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.settings -> true
            else -> super.onOptionsItemSelected(item)
        }
    }
}
