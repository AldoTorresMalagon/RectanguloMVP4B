package com.example.rectangulomvp4b

import Presentador.RectanguloPresentador
import Vista.RectanguloVista

fun main(){
    var objeto  = RectanguloVista()
    var presentador = RectanguloPresentador(objeto)
    objeto.setPresenter(presentador)
    println("=== Cálculo de Rectángulo ===")
    objeto.inicio()
}