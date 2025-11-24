package com.yazidsystems.sumadenumerosnaturales.funciones;

public class SumaNumerosNaturales {

    public static int SumaRecursiva(int numero){

        int res;

        if(numero==1){
            //Se termina la recursion
            return 1;
        }else{
            //Se llama a si misma la función con el parametro numero menos 1
            res = numero+SumaRecursiva(numero-1);
        }

        //Devuelve el resultado
        return res;
    }
}
