package com.bignerdranch.android.evsyukovaa_02_03

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView


class ResultFragment : Fragment() {

    // получаем переданные данные и отображаем итоговый счет
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_result,container,false)

        val tvMetersOut = view.findViewById<TextView>(R.id.tvMetersOut)
        val tvResultOut = view.findViewById<TextView>(R.id.tvResultOut)

        val btnToRegister = view.findViewById<Button>(R.id.btnToRegister)

        val meters = arguments?.getDouble("meters") ?: 0.0
        val cost = arguments?.getDouble("cost") ?: 0.0

        tvMetersOut.text = "$meters кв. метров"
        tvResultOut.text = "$cost тыс. руб."

        btnToRegister.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction().replace(R.id.fragment_container,
                LoginFragment()).commit()
        }



        return view
    }

}