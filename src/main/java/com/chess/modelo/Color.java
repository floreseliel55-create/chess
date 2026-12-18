package com.chess.modelo;
    // Enum que va a representar los colores de las piezas de ajedrez o turno
public enum Color {
    BLANCO,
    NEGRO;
    // metodo que devuelve el otro color sobre el que se llama
    public Color colorContrario(){
        if(this==BLANCO){
            return NEGRO;
        }
        else{
            return BLANCO;
        }
    }
    // metodo que en base al color de la pieza indica hacia que lado de la matriz se dirige el peon
    public int direccion(){
        if(this==BLANCO){
            return -1;
        }
        else{
            return +1;
        }
    }
}
