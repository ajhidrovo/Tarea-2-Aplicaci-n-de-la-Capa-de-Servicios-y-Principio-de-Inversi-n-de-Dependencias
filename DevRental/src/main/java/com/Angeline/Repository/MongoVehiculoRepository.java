package com.Angeline.Repository;

import com.Angeline.Modell.Vehiculo;

public class MongoVehiculoRepository implements IVehiculoRepository {

    @Override
    public void guardar(Vehiculo v) {
        System.out.println("Guardando en MongoDB...");
        System.out.println(v);
    }
}
