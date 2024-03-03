package com.example.bhartiye_jangannah.activities.homeActivities

import android.content.Intent
import android.os.AsyncTask
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bhartiye_jangannah.R
import com.example.bhartiye_jangannah.adapters.RecyclerViewAdapter
import com.example.bhartiye_jangannah.databinding.ActivityPopulationDetailsBinding
import com.example.bhartiye_jangannah.modals.CensusEntry
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class PopulationDetailsActivity : AppCompatActivity() {
    private lateinit var entryRecyclerView: RecyclerView
//    lateinit var recyclerViewAdapter: RecyclerViewAdapter
    private var arrayList= arrayListOf<CensusEntry>()
    lateinit var binding: ActivityPopulationDetailsBinding
    private lateinit var dbRef : DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityPopulationDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        entryRecyclerView=binding.recyclerView
        entryRecyclerView.layoutManager= LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        entryRecyclerView.setHasFixedSize(true)

        arrayList= arrayListOf<CensusEntry>()

        getCensusEntry()
    }
    private fun getCensusEntry() {
        binding.tvLoadingData.visibility= View.GONE
        binding.recyclerView.visibility= View.VISIBLE

        dbRef = FirebaseDatabase.getInstance().getReference("Census Entry")
        dbRef.addValueEventListener(object: ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                arrayList.clear()
                if(snapshot.exists()){
                    for(entrySnap in snapshot.children){
                        val entry = entrySnap.getValue(CensusEntry::class.java)
                        arrayList.add(entry!!)
                    }
                    val mAdapter = RecyclerViewAdapter(arrayList)
                    entryRecyclerView.adapter = mAdapter


                    entryRecyclerView.visibility = View.VISIBLE
                    binding.tvLoadingData.visibility= View.GONE
                }
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })
    }
}