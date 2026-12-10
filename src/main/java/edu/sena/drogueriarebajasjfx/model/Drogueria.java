package edu.sena.drogueriarebajasjfx.model;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.List;

public class Drogueria { // aqui vemos la logica central de todas las clasaes ya que es la clase madre
    private String direccion;
    private double nit;
    private String web;

    //relaciones
    private List<Venta> listVentaDrogueria;
    private List<Producto> listInventarioStock;
    private List<Persona> listpersonaDrogueria;
    private List<Inventario> listInventarioDrogueria;
    private List<Reporte> listReporteDrogueria;
    private List<Caja> listCajaDrogueria;
    private List<Devolucion> listDevolucionDrogueria;
    // --- PATRÓN OBSERVER (Lista de suscriptores) ---
    private List<ObservadorVencimiento> observadoresVencimiento = new ArrayList<>();
    public Drogueria(String direccion, List<Caja> listCajaDrogueria, List<Devolucion> listDevolucionDrogueria, List<Inventario> listInventarioDrogueria, List<Producto> listInventarioStock, List<Persona> listpersonaDrogueria, List<Reporte> listReporteDrogueria, List<Venta> listVentaDrogueria, double nit, String web) {
        this.direccion = direccion;
        this.listCajaDrogueria = listCajaDrogueria;
        this.listDevolucionDrogueria = listDevolucionDrogueria;
        this.listInventarioDrogueria = listInventarioDrogueria;
        this.listInventarioStock = listInventarioStock;
        this.listpersonaDrogueria = listpersonaDrogueria;
        this.listReporteDrogueria = listReporteDrogueria;
        this.listVentaDrogueria = listVentaDrogueria;
        this.nit = nit;
        this.web = web;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Caja> getListCajaDrogueria() {
        return listCajaDrogueria;
    }

    public void setListCajaDrogueria(List<Caja> listCajaDrogueria) {
        this.listCajaDrogueria = listCajaDrogueria;
    }

    public List<Devolucion> getListDevolucionDrogueria() {
        return listDevolucionDrogueria;
    }

    public void setListDevolucionDrogueria(List<Devolucion> listDevolucionDrogueria) {
        this.listDevolucionDrogueria = listDevolucionDrogueria;
    }

    public List<Inventario> getListInventarioDrogueria() {
        return listInventarioDrogueria;
    }

    public void setListInventarioDrogueria(List<Inventario> listInventarioDrogueria) {
        this.listInventarioDrogueria = listInventarioDrogueria;
    }

    public List<Producto> getListInventarioStock() {
        return listInventarioStock;
    }

    public void setListInventarioStock(List<Producto> listInventarioStock) {
        this.listInventarioStock = listInventarioStock;
    }

    public List<Persona> getListpersonaDrogueria() {
        return listpersonaDrogueria;
    }

    public void setListpersonaDrogueria(List<Persona> listpersonaDrogueria) {
        this.listpersonaDrogueria = listpersonaDrogueria;
    }

    public List<Reporte> getListReporteDrogueria() {
        return listReporteDrogueria;
    }

    public void setListReporteDrogueria(List<Reporte> listReporteDrogueria) {
        this.listReporteDrogueria = listReporteDrogueria;
    }

    public List<Venta> getListVentaDrogueria() {
        return listVentaDrogueria;
    }

    public void setListVentaDrogueria(List<Venta> listVentaDrogueria) {
        this.listVentaDrogueria = listVentaDrogueria;
    }

    public double getNit() {
        return nit;
    }

    public void setNit(double nit) {
        this.nit = nit;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String notificarVencimientos() {
        LocalDateTime ahora = LocalDateTime.now();
        StringBuilder mensaje = new StringBuilder();
        for (Producto p : listInventarioStock) {
            if (ahora.isAfter(p.getFechaVencimiento())) {
                mensaje.append("El producto ").append(p.getNombreProducto()).append(" está vencido.\n");
            } else {
                mensaje.append("El producto ").append(p.getNombreProducto()).append(" sigue vigente.\n");
            }
        }
        return mensaje.toString();
    }
//implementar gestion de inventario
    //incluir iva incluido en factura final


    // --- GESTIÓN DE PRODUCTOS ---

    public void crearProducto(Producto nuevoProducto) {
        listInventarioStock.add(nuevoProducto);
        if (nuevoProducto.getFechaVencimiento() != null
                && LocalDateTime.now().isAfter(nuevoProducto.getFechaVencimiento())) {
            notificarObservadoresVencimiento(nuevoProducto);
        }
    }

    public boolean actualizarProducto(String numSerie, Producto productoActualizado) {
        for (int i = 0; i < listInventarioStock.size(); i++) {
            if (listInventarioStock.get(i).getNumSerie().equals(numSerie)) {
                listInventarioStock.set(i, productoActualizado);
                return true;
            }
        }
        return false;
    }

    public boolean eliminarProducto(String numSerie) {
        return listInventarioStock.removeIf(p -> p.getNumSerie().equals(numSerie));
    }

    public Producto buscarProducto(String numSerie) {
        for (Producto p : listInventarioStock) {
            if (p.getNumSerie().equals(numSerie)) {
                return p;
            }
        }
        return null;
    }

    // --- GESTIÓN DE CLIENTES ---

    public void crearCliente(Cliente nuevoCliente) {
        listpersonaDrogueria.add(nuevoCliente);
    }

    public boolean eliminarCliente(String cedula) {
        return listpersonaDrogueria.removeIf(p -> p instanceof Cliente && p.getCedula().equals(cedula));
    }

    public boolean actualizarCliente(String cedula, Cliente clienteActualizado) {
        for (int i = 0; i < listpersonaDrogueria.size(); i++) {
            Persona p = listpersonaDrogueria.get(i);
            if (p instanceof Cliente && p.getCedula().equals(cedula)) {
                listpersonaDrogueria.set(i, clienteActualizado);
                return true;
            }
        }
        return false;
    }

    // --- GESTIÓN DE ADMINISTRATIVOS ---

    public void crearAdministrativo(Administrativo admin) {
        listpersonaDrogueria.add(admin);
    }

    public boolean eliminarAdministrativo(String cedula) {
        return listpersonaDrogueria.removeIf(p -> p instanceof Administrativo && p.getCedula().equals(cedula));
    }

    public boolean actualizarAdministrativo(String cedula, Administrativo adminActualizado) {
        for (int i = 0; i < listpersonaDrogueria.size(); i++) {
            Persona p = listpersonaDrogueria.get(i);
            if (p instanceof Administrativo && p.getCedula().equals(cedula)) {
                listpersonaDrogueria.set(i, adminActualizado);
                return true;
            }
        }
        return false;
    }

    // --- GESTIÓN DE VENDEDORES ---

    public void crearVendedor(Vendedor vendedor) {
        listpersonaDrogueria.add(vendedor);
    }

    public boolean eliminarVendedor(String cedula) {
        return listpersonaDrogueria.removeIf(p -> p instanceof Vendedor && p.getCedula().equals(cedula));
    }

    public boolean actualizarVendedor(String cedula, Vendedor vendedorActualizado) {
        for (int i = 0; i < listpersonaDrogueria.size(); i++) {
            Persona p = listpersonaDrogueria.get(i);
            if (p instanceof Vendedor && p.getCedula().equals(cedula)) {
                listpersonaDrogueria.set(i, vendedorActualizado);
                return true;
            }
        }
        return false;
    }

    // --- OTROS MÉTODOS ---

    public void mostrarReporte() {
        if (listReporteDrogueria != null) {
            for (Reporte r : listReporteDrogueria) {
                System.out.println(r.toString());
            }
        }
    }

    public String ideaFidelizacion() {
        return "Plan 'Cliente Oro': Por cada 10 compras superiores a $50.000, " +
                "el cliente recibe un bono del 15% de descuento en medicamentos genéricos.";
    }

    /**
     * Retorna la lista de devoluciones para ser mostrada en una tabla de la vista.
     */
    public List<Devolucion> mostrarDevoluciones() {
        return listDevolucionDrogueria;
    }


    // --- AUTENTICACIÓN DE ADMINISTRATIVO ---

    public Administrativo buscarAdministrativoPorCarnet(String carnet) {
        for (Persona p : listpersonaDrogueria) {
            if (p instanceof Administrativo) {
                Administrativo admin = (Administrativo) p;
                if (admin.getCarnetAdmin().equals(carnet)) {
                    return admin;
                }
            }
        }
        return null;
    }

    public String iniciarSesionAdmin(String carnet, String contrasenia) {
        Administrativo admin = buscarAdministrativoPorCarnet(carnet);
        if (admin == null) {
            return "No existe un administrativo con ese carnet.";
        }
        // Reutiliza directamente tu interfaz ISesion
        return admin.inicioSesion(contrasenia);
    }

//BUILDE
    // patron de diseño creacional Builder que no s soluciona la elaboracion de objetos largos
    //de forma mas facil sin confundir los datos que van en sus parametros, asi el codigo
    //se lee mas como un lenguaje natural y facilita el entendiemienot para futuro mantenimiento

    // --- GESTIÓN DE VENTAS (USANDO BUILDER) ---
    public void registrarVenta(double valorTotal, TipoDePago tipoDePago) {
        double nuevoId = listVentaDrogueria.size() + 1;
        String fechaActual = LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        Venta nuevaVenta = new Venta.Builder()
                .numDeVenta(nuevoId)
                .valor(valorTotal)
                .fecha(fechaActual)
                .tipoDePago(tipoDePago)
                .build();

        listVentaDrogueria.add(nuevaVenta);
    }

    // --- GESTIÓN DE DEVOLUCIONES (USANDO BUILDER) ---
    public void registrarDevolucion(Venta venta, String motivo) {
        String fechaActual = LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String detalleMotivo = "Venta #" + (int) venta.getNumDeVenta() + " - " + motivo;

        Devolucion nuevaDevolucion = new Devolucion.Builder()
                .fechaDevolucion(fechaActual)
                .motivoDevolucion(detalleMotivo)
                .productoDevolucion("Devolución de venta")
                .venta(venta)
                .build();

        listDevolucionDrogueria.add(nuevaDevolucion);
        if (venta.getListaDevoluciones() != null) {
            venta.getListaDevoluciones().add(nuevaDevolucion);
        }
    }

//metodos de suscripcion y notificacion para utilizar el patron Observer
    public void agregarObservadorVencimiento(ObservadorVencimiento observador) {
        observadoresVencimiento.add(observador);
    }

    public void eliminarObservadorVencimiento(ObservadorVencimiento observador) {
        observadoresVencimiento.remove(observador);
    }

    private void notificarObservadoresVencimiento(Producto producto) {
        for (ObservadorVencimiento obs : observadoresVencimiento) {
            obs.notificarProductoVencido(producto);
        }
    }
}
