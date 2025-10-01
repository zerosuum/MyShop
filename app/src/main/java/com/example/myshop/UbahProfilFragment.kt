package com.example.myshop

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myshop.databinding.FragmentUbahProfilBinding

class UbahProfilFragment : Fragment() {

    private var _binding: FragmentUbahProfilBinding? = null
    private val binding get() = _binding!!
    private val args: UbahProfilFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUbahProfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Terima dan tampilkan data awal dari ProfileFragment
        binding.edtNama.setText(args.nama)
        binding.edtNim.setText(args.nim)
        binding.txtProvinsiDipilih.text = args.provinsi

        // 2. Amati data provinsi yang dikirim kembali dari AddressFragment
        findNavController().currentBackStackEntry?.savedStateHandle?.getLiveData<String>("KEY_PROVINSI")?.observe(viewLifecycleOwner) { provinsiDariAddress ->
            binding.txtProvinsiDipilih.text = provinsiDariAddress
        }

        // 3. Pindah ke AddressFragment saat TextView provinsi ditekan
        binding.txtProvinsiDipilih.setOnClickListener {
            findNavController().navigate(R.id.action_ubahProfilFragment_to_addressFragment)
        }

        // 4. Kirim semua data kembali ke ProfileFragment saat tombol simpan utama ditekan
        binding.btnSimpanPerubahan.setOnClickListener {
            val namaBaru = binding.edtNama.text.toString()
            val nimBaru = binding.edtNim.text.toString()
            val provinsiBaru = binding.txtProvinsiDipilih.text.toString()

            findNavController().previousBackStackEntry?.savedStateHandle?.set("KEY_NAMA", namaBaru)
            findNavController().previousBackStackEntry?.savedStateHandle?.set("KEY_NIM", nimBaru)
            findNavController().previousBackStackEntry?.savedStateHandle?.set("KEY_PROVINSI", provinsiBaru)
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}