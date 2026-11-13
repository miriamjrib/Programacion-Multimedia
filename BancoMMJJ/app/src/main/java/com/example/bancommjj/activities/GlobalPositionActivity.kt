package com.example.bancommjj.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bancommjj.adapters.AccountsListener
import com.example.bancommjj.databinding.ActivityGlobalPositionBinding
import com.example.bancommjj.fragments.AccountsFragment
import com.example.bancommjj.fragments.AccountsMovementsFragment
import com.example.bancommjj.pojo.Cliente
import com.example.bancommjj.pojo.Cuenta

class GlobalPositionActivity : AppCompatActivity(), AccountsListener {

    private lateinit var binding: ActivityGlobalPositionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityGlobalPositionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // Recuperamos el cliente
        val cliente = intent.getSerializableExtra("Cliente") as Cliente

        // Cargamos el Fragment de las cuentas
        if (savedInstanceState == null) {

            val accountsContainer = binding.fragmentAccounts
            val fragmentContainer = binding.fragmentContainer

            if (accountsContainer != null) {
                // Estamos en tablet
                supportFragmentManager.beginTransaction()
                    .replace(
                        accountsContainer.id,
                        AccountsFragment.newInstance(cliente)
                    )
                    .commit()

            } else if (fragmentContainer != null) {
                // Estamos en móvil
                supportFragmentManager.beginTransaction()
                    .replace(
                        fragmentContainer.id,
                        AccountsFragment.newInstance(cliente)
                    )
                    .commit()
            }
        }
    }

    override fun onAccountSelected(cuenta: Cuenta) {

        val movementsContainer = binding.fragmentMovements

        if (movementsContainer != null) {
            // En tablet mostramos los movimientos en el panel derecho
            supportFragmentManager.beginTransaction()
                .replace(
                    movementsContainer.id,
                    AccountsMovementsFragment.newInstance(cuenta)
                )
                .commit()

        } else {
            // En móvil abrimos la segunda Activity
            val intent = Intent(this, GlobalPositionDetailsActivity::class.java)
            intent.putExtra("Cuenta", cuenta)
            startActivity(intent)
        }
    }
}
