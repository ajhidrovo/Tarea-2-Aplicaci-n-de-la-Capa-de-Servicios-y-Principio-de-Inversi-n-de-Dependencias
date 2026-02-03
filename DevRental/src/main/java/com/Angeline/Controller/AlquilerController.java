package com.Angeline.Controller;

import com.Angeline.Modell.Vehiculo;
import com.Angeline.Service.VehiculoService;

public class AlquilerController {
    private VehiculoService service;

    public AlquilerController(VehiculoService service) {
        this.service = service;
    }

    public void registrarVehiculo(String placa, String marca, int modelo, double precioDia) {
        Vehiculo v = new Vehiculo(placa, marca, modelo, precioDia);
        service.registrarVehiculo(v);
    }
}
