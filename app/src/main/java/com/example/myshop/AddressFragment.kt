package com.example.myshop

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myshop.databinding.FragmentAddressBinding

class AddressFragment : Fragment() {

    private var _binding: FragmentAddressBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Spinner dengan daftar provinsi dari strings.xml
        val provinces = resources.getStringArray(R.array.provinces)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, provinces)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerProvinces.adapter = adapter

        // Saat tombol Selesai/Simpan ditekan
        binding.btnDone.setOnClickListener {
            val provinsiTerpilih = binding.spinnerProvinces.selectedItem.toString()

            // Kirim data provinsi terpilih kembali ke fragment sebelumnya (UbahProfilFragment)
            findNavController().previousBackStackEntry?.savedStateHandle?.set("KEY_PROVINSI", provinsiTerpilih)

            // Kembali ke layar sebelumnya
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}