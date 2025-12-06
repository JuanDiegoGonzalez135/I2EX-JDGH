package utez.edu.mx.disserver.modules;

public class DTODes {
    double cant;
    double des;

    public DTODes(double cant, double des) {
        this.cant = cant;
        this.des = des;
    }

    public DTODes() {
    }

    public double getCant() {
        return cant;
    }

    public void setCant(double cant) {
        this.cant = cant;
    }

    public double getDes() {
        return des;
    }

    public void setDes(double des) {
        this.des = des;
    }
}
