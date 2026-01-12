package com.brnaime.acitivitylifecycle

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.brnaime.acitivitylifecycle.databinding.FragmentTestBinding

class TestFragment : Fragment() {

    private lateinit var binding: FragmentTestBinding
    private var fragmentListener: TestFragmentListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        fragmentListener = context as TestFragmentListener
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTestBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textViewTestFragment.text = "Test Fragment - onViewCreated() code!"
        binding.buttonClearScreen.setOnClickListener {
            fragmentListener?.clearActivityScreen()
        }

    }


    override fun onDetach() {
        super.onDetach()
        fragmentListener = null
    }

    interface TestFragmentListener{
        fun clearActivityScreen()
    }


}