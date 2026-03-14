package br.com.exercicio.conversortemperaturas.service;

import org.springframework.stereotype.Service;

@Service
public class TemperaturaService {
    public double celsiusParaFahrenheit(double c) {
        return (9.0 / 5) * (c + 32);
    }

    public double fahrenheitParaCelsius(double f) {
        return (5.0 / 9) * (f - 32);
    }

    public double celsiusParaKelvin(double c) {
        return c + 273.15;
    }

    public double kelvinParaCelsius(double k) {
        return k - 273.15;
    }

    public double fahrenheitParaKelvin(double f) {
        return ((5.0 / 9) * (f - 32)) + 273.15;
    }

    public double kelvinParaFahrenheit(double k) {
        return ((9.0 / 5) * (k - 273.15)) + 32;
    }

    private boolean temperaturaValida(double valor, String unidade){

        return switch (unidade) {
            case "k" -> valor >= 0;
            case "c" -> valor >= -273.15;
            case "f" -> valor >= -459.67;
            default -> false;
        };

    }

    public String converter(double valor, String origem, String destino){
        if (!temperaturaValida(valor, origem)) {
            return "Temperatura inválida para a unidade de origem.";
        }
        double resultado;

        if (origem.equals(destino)) {
            resultado = valor;
        } else if (origem.equals("C") && destino.equals("F")) {
            resultado = celsiusParaFahrenheit(valor);
        } else if (origem.equals("F") && destino.equals("C")) {
            resultado = fahrenheitParaCelsius(valor);
        } else if (origem.equals("C") && destino.equals("K")) {
            resultado = celsiusParaKelvin(valor);
        } else if (origem.equals("K") && destino.equals("C")) {
            resultado = kelvinParaCelsius(valor);
        } else if (origem.equals("F") && destino.equals("K")) {
            resultado = fahrenheitParaKelvin(valor);
        } else if (origem.equals("K") && destino.equals("F")) {
            resultado = kelvinParaFahrenheit(valor);
        } else {
            return "Unidade inválida.";
        }

        return String.format("%.2f", resultado);
    }

}

