package com.example.dialercontacts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ContactsAdapter : ListAdapter<ContactItem, ContactsAdapter.ViewHolder>(DIFF) {
	class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
		private val name: TextView = itemView.findViewById(R.id.name)
		private val phone: TextView = itemView.findViewById(R.id.phone)
		fun bind(item: ContactItem) {
			name.text = item.displayName
			phone.text = item.phoneNumber
		}
	}

	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
		val view = LayoutInflater.from(parent.context).inflate(R.layout.item_contact, parent, false)
		return ViewHolder(view)
	}

	override fun onBindViewHolder(holder: ViewHolder, position: Int) {
		holder.bind(getItem(position))
	}

	companion object {
		val DIFF = object : DiffUtil.ItemCallback<ContactItem>() {
			override fun areItemsTheSame(oldItem: ContactItem, newItem: ContactItem): Boolean {
				return oldItem.displayName == newItem.displayName && oldItem.phoneNumber == newItem.phoneNumber
			}

			override fun areContentsTheSame(oldItem: ContactItem, newItem: ContactItem): Boolean {
				return oldItem == newItem
			}
		}
	}
}