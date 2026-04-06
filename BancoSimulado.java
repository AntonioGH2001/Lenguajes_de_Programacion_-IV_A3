/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ldpiv_actividad2;

public class BancoSimulado {

    public static double saldo = 1000.0; // saldo inicial

    public static double obtenerSaldo() {
        return saldo;
    }

    public static void depositar(double monto) {
        saldo += monto;
    }

    public static boolean retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}