package com.trungchau.demorecyclerview.screens.basic

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.trungchau.demorecyclerview.databinding.FragmentBasicBinding

class BasicFragment : Fragment() {

    private var _binding: FragmentBasicBinding? = null
    private val binding get() = _binding!!
    private val viewModel: BasicViewModel by viewModels()

    private lateinit var adapter: BasicAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBasicBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = BasicAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter.apply {
//            setHasStableIds(true)
        }

//        binding.recyclerView.getRecycledViewPool().


        viewModel.items.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
        viewModel.loadData()

        binding.btnNotify.setOnClickListener {
            adapter.notifyDataSetChanged()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = BasicFragment()
    }
}