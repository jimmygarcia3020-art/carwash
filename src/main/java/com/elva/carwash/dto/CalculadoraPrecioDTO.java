package com.elva.carwash.dto;

import java.util.Map;

public class CalculadoraPrecioDTO {

    private static final Map<String, Map<String, Double>> PRECIOS = Map.of(

            "fast", Map.of(
                    "auto", 20.0,
                    "camioneta_mediana", 25.0,
                    "camioneta_grande", 30.0,
                    "van", 35.0
            ),

            "ejecutivo", Map.of(
                    "auto", 30.0,
                    "camioneta_mediana", 35.0,
                    "camioneta_grande", 40.0,
                    "van", 50.0
            ),

            "premiun", Map.of(
                    "auto", 50.0,
                    "camioneta_mediana", 55.0,
                    "camioneta_grande", 60.0,
                    "van", 95.0
            ),

            "gold", Map.of(
                    "auto", 70.0,
                    "camioneta_mediana", 85.0,
                    "camioneta_grande", 90.0,
                    "van", 120.0
            )
    );

    public static Double obtenerPrecio(String tipoServicio, String tipoVehiculo) {

        tipoServicio = tipoServicio.toLowerCase();
        tipoVehiculo = tipoVehiculo.toLowerCase();

        if (!PRECIOS.containsKey(tipoServicio)) {
            throw new IllegalArgumentException("Tipo de servicio inválido");
        }

        if (!PRECIOS.get(tipoServicio).containsKey(tipoVehiculo)) {
            throw new IllegalArgumentException("Tipo de vehículo inválido");
        }

        return PRECIOS.get(tipoServicio).get(tipoVehiculo);
    }
}