package com.Angeline.Service;
import com.Angeline.Modell.Vehiculo;
import com.Angeline.Repository.IVehiculoRepository;
public class VehiculoService {
    private IVehiculoRepository repository;
    public VehiculoService(IVehiculoRepository repository) {
        this.repository = repository;
    }
    public void registrarVehiculo(Vehiculo v) {
        if (v.getPlaca() == null || v.getPlaca().isEmpty()) {
            throw new IllegalArgumentException("La placa es obligatoria");
        }

        if (v.getPrecioDia() <= 0) {
            throw new IllegalArgumentException("El precio por día debe ser mayor a 0");
        }

        if (v.getModelo() < 2000) {
            throw new IllegalArgumentException("El modelo debe ser mayor o igual a 2000");
        }

        repository.guardar(v);

        System.out.println("Vehículo registrado correctamente.");
    }
}
