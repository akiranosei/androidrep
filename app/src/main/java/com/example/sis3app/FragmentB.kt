package com.example.sis3app

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.sis3app.databinding.FragmentBBinding

class FragmentB : Fragment() {

    private var _binding: FragmentBBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = FragmentBArgs.fromBundle(requireArguments())
        binding.textViewData.text = args.message

        binding.buttonBackToA.setOnClickListener {
            findNavController().popBackStack()
        }
        binding.recyclerViewContent.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())
        binding.recyclerViewContent.adapter = ContentAdapter(
            imageUrl = "https://png.pngtree.com/png-vector/20200625/ourmid/pngtree-red-heart-shape-simple-handwriting-thank-you-for-coming-svg-phrase-png-image_97752.jpg",
            contentText = " " )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
