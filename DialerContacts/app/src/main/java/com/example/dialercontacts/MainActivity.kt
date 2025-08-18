package com.example.dialercontacts

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.example.dialercontacts.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
	private lateinit var binding: ActivityMainBinding

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		binding = ActivityMainBinding.inflate(layoutInflater)
		setContentView(binding.root)

		if (savedInstanceState == null) {
			supportFragmentManager.commit {
				replace(R.id.nav_host_fragment, DialerFragment.newInstance())
			}
		}

		binding.bottomNav.setOnItemSelectedListener { item ->
			when (item.itemId) {
				R.id.nav_dialer -> {
					supportFragmentManager.commit {
						replace(R.id.nav_host_fragment, DialerFragment.newInstance())
					}
					true
				}
				R.id.nav_contacts -> {
					supportFragmentManager.commit {
						replace(R.id.nav_host_fragment, ContactsFragment.newInstance())
					}
					true
				}
				else -> false
			}
		}
	}
}