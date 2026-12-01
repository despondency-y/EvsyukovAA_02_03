package com.bignerdranch.android.evsyukovaa_02_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView


class CalcFragment : Fragment(){

    // создаем экран расчета, настраиваем выпадающий список и считаем стоимость квартиры

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_calc,container,false)

        val tvBack = view.findViewById<TextView>(R.id.tvBack)
        val spinner = view.findViewById<Spinner>(R.id.spinnerFlatType)
        val etMeters = view.findViewById<EditText>(R.id.etMeters)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        val flatTypes = arrayOf("1. 1-0 комнатная квартира", "2. 2-х комнатная квартира", "3. 3-х комнатная квартира", "4. Студия")

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, flatTypes)
        spinner.adapter = adapter

        tvBack.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction().replace(R.id.fragment_container,
                LoginFragment()).commit()
        }

        btnCalculate.setOnClickListener {
            val meters = etMeters.text.toString().toDoubleOrNull()


            if (meters == null || meters <= 0){
                Toast.makeText(requireContext(),"Введите количество метров", Toast.LENGTH_SHORT).show()

                return@setOnClickListener
            }

            val pricePerMeter = 100.0

            val totalCost = when (spinner.selectedItemPosition){
                0 -> pricePerMeter * meters * 1.4
                1 -> pricePerMeter * meters
                2 -> pricePerMeter * meters * 0.8
                3 -> pricePerMeter * meters * 1.1
                else -> 0.0
            }

            val resultFragment = ResultFragment()
            val bundle = Bundle()
            bundle.putDouble("meters",meters)
            bundle.putDouble("cost",totalCost)

            resultFragment.arguments = bundle

            requireActivity().supportFragmentManager.beginTransaction().replace(R.id.fragment_container,resultFragment).commit()
        }


        return view
    }

}