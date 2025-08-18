package com.example.dialercontacts

import android.Manifest
import android.content.pm.PackageManager
import android.database.Cursor
import android.os.Bundle
import android.provider.ContactsContract
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ContactsFragment : Fragment() {
	private lateinit var recyclerView: RecyclerView
	private lateinit var searchEditText: EditText
	private val adapter = ContactsAdapter()

	private val requestPermission = registerForActivityResult(
		ActivityResultContracts.RequestPermission()
	) { granted ->
		if (granted) loadContacts("")
	}

	override fun onCreateView(
		inflater: LayoutInflater,
		container: ViewGroup?,
		savedInstanceState: Bundle?
	): View? = inflater.inflate(R.layout.fragment_contacts, container, false)

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)
		recyclerView = view.findViewById(R.id.recycler)
		recyclerView.layoutManager = LinearLayoutManager(requireContext())
		recyclerView.adapter = adapter
		searchEditText = view.findViewById(R.id.search)

		searchEditText.addTextChangedListener(object : TextWatcher {
			override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
			override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
			override fun afterTextChanged(s: Editable?) {
				loadContacts(s?.toString() ?: "")
			}
		})

		ensurePermissionAndLoad()
	}

	private fun ensurePermissionAndLoad() {
		when (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.READ_CONTACTS)) {
			PackageManager.PERMISSION_GRANTED -> loadContacts("")
			else -> requestPermission.launch(Manifest.permission.READ_CONTACTS)
		}
	}

	private fun loadContacts(query: String) {
		val contacts = mutableListOf<ContactItem>()
		val selectionArgs = if (query.isNotBlank()) arrayOf("%$query%") else null
		val selection = if (query.isNotBlank()) "${ContactsContract.Contacts.DISPLAY_NAME_PRIMARY} LIKE ?" else null
		val cursor: Cursor? = requireContext().contentResolver.query(
			ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
			arrayOf(
				ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
				ContactsContract.CommonDataKinds.Phone.NUMBER
			),
			selection,
			selectionArgs,
			"${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} ASC"
		)
		cursor?.use {
			val nameIndex = it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
			val phoneIndex = it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER)
			while (it.moveToNext()) {
				val name = it.getString(nameIndex)
				val phone = it.getString(phoneIndex)
				contacts.add(ContactItem(name, phone))
			}
		}
		adapter.submitList(contacts)
	}

	companion object {
		fun newInstance(): ContactsFragment = ContactsFragment()
	}
}