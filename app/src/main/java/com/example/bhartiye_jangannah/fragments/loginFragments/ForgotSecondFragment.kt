package com.example.bhartiye_jangannah.fragments.loginFragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.navigation.fragment.findNavController
import com.example.bhartiye_jangannah.R
import com.example.bhartiye_jangannah.databinding.FragmentForgotSecondBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
lateinit var binding: FragmentForgotSecondBinding

/**
 * A simple [Fragment] subclass.
 * Use the [ForgotSecondFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ForgotSecondFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding= FragmentForgotSecondBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.etOtpDigit1.addTextChangedListener(OtpTextWatcher(binding.etOtpDigit1, binding.etOtpDigit2))
        binding.etOtpDigit2.addTextChangedListener(OtpTextWatcher(binding.etOtpDigit2, binding.etOtpDigit3))
        binding.etOtpDigit3.addTextChangedListener(OtpTextWatcher(binding.etOtpDigit3, binding.etOtpDigit4))
        binding.etOtpDigit4.addTextChangedListener(OtpTextWatcher(binding.etOtpDigit4, null))



        binding.btnReset.setOnClickListener {
            if(binding.etOtpDigit1.text.toString().isNullOrEmpty()
                ||binding.etOtpDigit2.text.toString().isNullOrEmpty()
                ||binding.etOtpDigit3.text.toString().isNullOrEmpty()
                ||binding.etOtpDigit4.text.toString().isNullOrEmpty()){
                binding.etOtpDigit4.error="Enter OTP"
            }
            else {
                findNavController().navigate(R.id.loginFragment)
            }
        }
    }

    class OtpTextWatcher(private val currentEditText: EditText, private val nextEditText: EditText?) :
        TextWatcher {

        override fun afterTextChanged(s: Editable?) {
            if (s?.length == 1 && nextEditText != null) {
                nextEditText.requestFocus()
            }
        }
        override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

        }

        override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

        }

    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ForgotSecondFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ForgotSecondFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}