package com.Angeline.Modell;

public class Vehiculo {
        private String placa;
        private String marca;
        private int modelo;
        private double precioDia;

        public Vehiculo(String placa, String marca, int modelo, double precioDia) {
            this.placa = placa;
            this.marca = marca;
            this.modelo = modelo;
            this.precioDia = precioDia;
        }

        public String getPlaca() {
            return placa;
        }

        public void setPlaca(String placa) {
            this.placa = placa;
        }

        public String getMarca() {
            return marca;
        }

        public int getModelo() {
            return modelo;
        }

        public double getPrecioDia() {
            return precioDia;
        }

        @Override
        public String toString() {
            return "Vehiculo{" +
                    "placa='" + placa + '\'' +
                    ", marca='" + marca + '\'' +
                    ", modelo=" + modelo +
                    ", precioDia=" + precioDia +
                    '}';
        }
    }


