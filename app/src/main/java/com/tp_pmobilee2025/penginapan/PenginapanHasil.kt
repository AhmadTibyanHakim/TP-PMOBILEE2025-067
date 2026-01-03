package com.tp_pmobilee2025.penginapan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.tp_pmobilee2025.DetailPenginapanActivity
import com.tp_pmobilee2025.Penginapan
import com.tp_pmobilee2025.PenginapanAdapter
import com.tp_pmobilee2025.databinding.PenginapanHasilBinding
import android.content.Intent

class PenginapanHasil : Fragment() {

    private var _binding: PenginapanHasilBinding? = null
    private val binding get() = _binding!!

    private lateinit var hasilList: List<Penginapan>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Ambil data yang dikirim dari fragment pencarian
        hasilList = arguments?.getParcelableArrayList<Penginapan>("hasil_pencarian") ?: emptyList()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = PenginapanHasilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvHasilPencarian.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvHasilPencarian.adapter = PenginapanAdapter(hasilList) { penginapan ->
            val intent = Intent(requireContext(), DetailPenginapanActivity::class.java)
            intent.putExtra("penginapan", penginapan)
            startActivity(intent)
        }

        if (hasilList.isEmpty()) {
            binding.tvEmpty.visibility = View.VISIBLE
            binding.rvHasilPencarian.visibility = View.GONE
        } else {
            binding.tvEmpty.visibility = View.GONE
            binding.rvHasilPencarian.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}