/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miempresa.ej8;

public class FirmaDigital {
    private String codigoHash;
    private String fecha;
    private Usuario usuario;   // Agregación

    public FirmaDigital(String codigoHash, String fecha, Usuario usuario) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "FirmaDigital{hash=" + codigoHash + ", fecha=" + fecha +
               ", usuario=" + usuario + "}";
    }
}
