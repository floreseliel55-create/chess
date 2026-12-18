package com.chess.modelo;
    // casilla del tablero (fila y columna de 0 a 7) solo guarda datos
public record Posicion(int fila, int columna) {
    // metodo que dice si una posicion se sale del tablero o no(ilegal)
    public boolean posicionIlegal(){
        return fila>7 || columna>7 || fila<0 || columna<0;
    }
}
