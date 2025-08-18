package com.example.dialercontacts

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class DialerFragment : Fragment() {
	private lateinit var phoneEditText: EditText

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View? {
		return inflater.inflate(R.layout.fragment_dialer, container, false)
	}

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)
		phoneEditText = view.findViewById(R.id.edit_phone)

		val keys = listOf(
			R.id.key_0 to "0",
			R.id.key_1 to "1",
			R.id.key_2 to "2",
			R.id.key_3 to "3",
			R.id.key_4 to "4",
			R.id.key_5 to "5",
			R.id.key_6 to "6",
			R.id.key_7 to "7",
			R.id.key_8 to "8",
			R.id.key_9 to "9",
			R.id.key_star to "*",
			R.id.key_hash to "#",
		)
		keys.forEach { (id, value) ->
			view.findViewById<Button>(id).setOnClickListener {
				phoneEditText.append(value)
			}
		}

		view.findViewById<Button>(R.id.btn_call).setOnClickListener {
			val number = phoneEditText.text.toString()
			if (number.isNotBlank()) {
				val intent = Intent(Intent.ACTION_DIAL).apply {
					data = Uri.parse("tel:$number")
				}
				startActivity(intent)
			}
		}
	}

	companion object {
		fun newInstance(): DialerFragment = DialerFragment()
	}
}