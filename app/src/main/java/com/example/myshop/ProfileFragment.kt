package com.example.myshop

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myshop.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Mengamati data yang dikirim kembali dari UbahProfilFragment
        val savedStateHandle = findNavController().currentBackStackEntry?.savedStateHandle
        savedStateHandle?.getLiveData<String>("KEY_NAMA")?.observe(viewLifecycleOwner) { namaBaru ->
            binding.txtNama.text = namaBaru
        }
        savedStateHandle?.getLiveData<String>("KEY_NIM")?.observe(viewLifecycleOwner) { nimBaru ->
            binding.txtNim.text = nimBaru
        }
        savedStateHandle?.getLiveData<String>("KEY_PROVINSI")?.observe(viewLifecycleOwner) { provinsiBaru ->
            binding.txtProvinsi.text = provinsiBaru
        }

        // 2. Mengirim data ke UbahProfilFragment saat tombol ditekan
        binding.btnUbah.setOnClickListener {
            val action = ProfileFragmentDirections.actionProfileFragmentToUbahProfilFragment(
                nama = binding.txtNama.text.toString(),
                nim = binding.txtNim.text.toString(),
                provinsi = binding.txtProvinsi.text.toString()
            )
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}