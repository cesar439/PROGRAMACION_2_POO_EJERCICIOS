package ejercicios_semana_9.s9_poo_1_sesion.gestion;

import ejercicios_semana_9.s9_poo_1_sesion.modelo.Sesion;

public class GestorSesiones {
    public String mostrarDetalle(Sesion s) {
        return "IP: " + s.getIpConexion() + " | Inicio: " + s.getHoraInicio() + " | Usuario: " + s.getUsuario().mostrarInfo();
    }
}