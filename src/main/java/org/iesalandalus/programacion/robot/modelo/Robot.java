package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class Robot {
    private Zona zona;
    private Orientacion orientacion;
    private Coordenada coordenada;

    public Robot() {
        setZona(new Zona());
        setOrientacion(Orientacion.NORTE);
        setCoordenada(getZona().getCentro());
    }

    public Robot(Zona zona){
        setZona(zona);
        setOrientacion(Orientacion.NORTE);
        setCoordenada(getZona().getCentro());
    }

    public Robot(Zona zona, Orientacion orientacion) {
        setZona(zona);
        setOrientacion(orientacion);
        setCoordenada(getZona().getCentro());
    }

    public Robot(Zona zona, Orientacion orientacion, Coordenada coordenada) {
        setZona(zona);
        setOrientacion(orientacion);
        setCoordenada(coordenada);
    }

    public Robot(Robot robot) {
        Objects.requireNonNull(robot,"El robot no puede ser nulo.");
        zona = robot.zona;
        orientacion = robot.orientacion;
        coordenada = robot.coordenada;
    }

    public Zona getZona() {
        return zona;
    }

    private void setZona(Zona zona) {
        if (zona == null) {
            throw new NullPointerException("La zona no puede ser nula.");
        } else {
            this.zona = zona;
        }
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    private void setOrientacion(Orientacion orientacion) {
        if (orientacion == null) {
            throw new NullPointerException("La orientación no puede ser nula.");
        } else {
            this.orientacion = orientacion;
        }
    }

    public Coordenada getCoordenada() {
        return coordenada;
    }

    private void setCoordenada(Coordenada coordenada) {
        if (coordenada == null) {
            throw new NullPointerException("La coordenada no puede ser nula.");
        }
        if (getZona().pertenece(coordenada)) {
            this.coordenada = coordenada;
        } else {
            throw new IllegalArgumentException("La coordenada no pertenece a la zona.");
        }
    }

    public void avanzar() throws RobotExcepcion {
        Coordenada avanzarCoordenada = switch (orientacion) {
            case NORTE -> new Coordenada(getCoordenada().x(),getCoordenada().y() + 1);
            case NORESTE -> new Coordenada(getCoordenada().x() + 1,getCoordenada().y() + 1);
            case ESTE -> new Coordenada(getCoordenada().x() + 1,getCoordenada().y());
            case SURESTE -> new Coordenada(getCoordenada().x() + 1,getCoordenada().y() - 1);
            case SUR -> new Coordenada(getCoordenada().x(),getCoordenada().y() - 1);
            case SUROESTE -> new Coordenada(getCoordenada().x() - 1,getCoordenada().y() - 1);
            case OESTE -> new Coordenada(getCoordenada().x() - 1,getCoordenada().y());
            case NOROESTE -> new Coordenada(getCoordenada().x() - 1,getCoordenada().y() + 1);
        };
        if(getZona().pertenece(avanzarCoordenada)) {
            this.coordenada = avanzarCoordenada;
        } else {
            throw new RobotExcepcion("No se puede avanzar, ya que se sale de la zona.");
        }
    }

    public void girarALaDerecha() {
        switch (this.orientacion) {
            case NORTE -> this.orientacion = Orientacion.NORESTE;
            case NORESTE -> this.orientacion = Orientacion.ESTE;
            case ESTE -> this.orientacion = Orientacion.SURESTE;
            case SURESTE -> this.orientacion = Orientacion.SUR;
            case SUR -> this.orientacion = Orientacion.SUROESTE;
            case SUROESTE -> this.orientacion = Orientacion.OESTE;
            case OESTE -> this.orientacion = Orientacion.NOROESTE;
            case NOROESTE -> this.orientacion = Orientacion.NORTE;
        }
    }
    public void girarALaIzquierda() {
        switch (this.orientacion) {
            case NORTE -> this.orientacion = Orientacion.NOROESTE;
            case NOROESTE -> this.orientacion = Orientacion.OESTE;
            case OESTE -> this.orientacion = Orientacion.SUROESTE;
            case SUROESTE -> this.orientacion = Orientacion.SUR;
            case SUR -> this.orientacion = Orientacion.SURESTE;
            case SURESTE -> this.orientacion = Orientacion.ESTE;
            case ESTE -> this.orientacion = Orientacion.NORESTE;
            case NORESTE -> this.orientacion = Orientacion.NORTE;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Robot robot)) return false;
        return Objects.equals(zona, robot.zona) && orientacion == robot.orientacion && Objects.equals(coordenada, robot.coordenada);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zona, orientacion, coordenada);
    }

    @Override
    public String toString() {
        return "Robot{" + "zona=" + zona + ", orientación=" + orientacion + ", coordenada=" + coordenada + '}';
    }
}