public class Venta {
    private Integer codigo;
    private String nombre;
    private int cantidad_vendida;
    private float valor_total;
    public Integer getCodigo() {
        return codigo;
    }
    public Venta(Integer codigo, String nombre, int cantidad_vendida, float valor_total) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad_vendida = cantidad_vendida;
        this.valor_total = valor_total;
    }
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCantidad_vendida() {
        return cantidad_vendida;
    }
    public void setCantidad_vendida(int cantidad_vendida) {
        this.cantidad_vendida = cantidad_vendida;
    }
    public float getValor_total() {
        return valor_total;
    }
    public void setValor_total(float valor_total) {
        this.valor_total = valor_total;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((codigo == null) ? 0 : codigo.hashCode());
        result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
        result = prime * result + cantidad_vendida;
        result = prime * result + Float.floatToIntBits(valor_total);
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Venta other = (Venta) obj;
        if (codigo == null) {
            if (other.codigo != null)
                return false;
        } else if (!codigo.equals(other.codigo))
            return false;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        if (cantidad_vendida != other.cantidad_vendida)
            return false;
        if (Float.floatToIntBits(valor_total) != Float.floatToIntBits(other.valor_total))
            return false;
        return true;
    }

    
}
