package com.example.budgetapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.budgetapp.databinding.TransactionItemBinding
import com.example.budgetapp.model.ExpenseEntity
import com.example.budgetapp.utils.DateUtils

class TransactionAdapter(
    private var transactions: List<ExpenseEntity>,
    private val onExpenseClicked: (ExpenseEntity) -> Unit
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    inner class TransactionViewHolder(val binding: TransactionItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val binding = TransactionItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TransactionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]

        with(holder.binding) {
            tvTitle.text = transaction.title
            tvCategory.text = transaction.categoryName
            tvDescription.text = transaction.description
            tvTimeStamp.text =
                "${DateUtils.formatDate(transaction.expenseDate)} | ${transaction.startTime} - ${transaction.endTime}"
            tvAmount.text = "R ${String.format("%.2f", transaction.amount)}"
            tvAmount.setTextColor(
                ContextCompat.getColor(root.context, android.R.color.holo_red_dark)
            )
            tvPhotoStatus.text = if (transaction.photoUri.isNullOrBlank()) "No photo" else "Tap to view photo"
            root.setOnClickListener { onExpenseClicked(transaction) }
        }
    }

    override fun getItemCount(): Int = transactions.size

    fun updateData(newTransactions: List<ExpenseEntity>) {
        transactions = newTransactions
        notifyDataSetChanged()
    }
}
