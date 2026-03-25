public class PabellonCirugia {
    private int numero;
    private String especialidad;
    private EstadoPabellon estado;

    public PabellonCirugia(int numero, String especialidad) {
        this.numero = numero;
        this.especialidad = especialidad;
        this.estado = EstadoPabellon.DISPONIBLE;
    }

    public int getNumero() {
        return numero;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public EstadoPabellon getEstado() {
        return estado;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setEstado(EstadoPabellon estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        String textoEstado;

        if (estado == EstadoPabellon.OCUPADO) {
            textoEstado = "ocupado";
        } else {
            textoEstado = "disponible";
        }

        return numero + "," + especialidad + "," + textoEstado;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (!(obj instanceof PabellonCirugia)) {
            return false;
        }

        PabellonCirugia otro = (PabellonCirugia) obj;
        return this.numero == otro.numero;
    }
}