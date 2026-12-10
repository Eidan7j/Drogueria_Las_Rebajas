<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="edu.sena.drogueriarebajasjfx.model.Cliente" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Droguerías Las Rebajas - Gestión de Clientes</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f4f6f9; }
        h1, h2 { color: #003366; }
        .container { display: flex; gap: 30px; }
        .form-box { background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); width: 350px; }
        .table-box { flex-grow: 1; background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input[type="text"] { width: 100%; padding: 8px; margin-top: 5px; box-sizing: border-box; }
        button { margin-top: 15px; padding: 10px 15px; background-color: #0056b3; color: white; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background-color: #003d80; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #003366; color: white; }
        .alert { padding: 10px; margin-bottom: 15px; border-radius: 4px; background-color: #d4edda; color: #155724; }
        .btn-delete { color: #dc3545; text-decoration: none; font-weight: bold; }
    </style>
</head>
<body>

<h1>Droguerías Las Rebajas - Módulo Web de Clientes</h1>

<!-- Mensaje de notificación JSP -->
<%
    String mensaje = (String) request.getAttribute("mensaje");
    if (mensaje != null) {
%>
<div class="alert"><%= mensaje %></div>
<% } %>

<div class="container">
    <!-- Formulario HTML con método POST -->
    <div class="form-box">
        <h2>Registrar / Actualizar Cliente</h2>
        <form action="ClienteServlet" method="POST">
            <input type="hidden" name="accion" value="guardar">

            <label for="cedula">Cédula:</label>
            <input type="text" id="cedula" name="cedula" required>

            <label for="nombrePersona">Nombre Completo:</label>
            <input type="text" id="nombrePersona" name="nombrePersona" required>

            <label for="dirreccion">Dirección:</label>
            <input type="text" id="dirreccion" name="dirreccion" required>

            <label for="targetaCliente">Tarjeta Cliente:</label>
            <input type="text" id="targetaCliente" name="targetaCliente" required>

            <button type="submit">Guardar Cliente</button>
        </form>
    </div>

    <!-- Tabla JSP con datos traídos del Servlet -->
    <div class="table-box">
        <h2>Listado de Clientes Registrados</h2>
        <table>
            <thead>
            <tr>
                <th>Cédula</th>
                <th>Nombre</th>
                <th>Dirección</th>
                <th>Tarjeta Cliente</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Cliente> lista = (List<Cliente>) request.getAttribute("listaClientes");
                if (lista != null && !lista.isEmpty()) {
                    for (Cliente c : lista) {
            %>
            <tr>
                <td><%= c.getCedula() %></td>
                <td><%= c.getNombrePersona() %></td>
                <td><%= c.getDirreccion() %></td>
                <td><%= c.getTargetaCliente() %></td>
                <td>
                    <!-- Método GET utilizado para eliminar regitro por URL -->
                    <a class="btn-delete" href="ClienteServlet?accion=eliminar&cedula=<%= c.getCedula() %>"
                       onclick="return confirm('¿Está seguro de eliminar este cliente?');">Eliminar</a>
                </td>
            </tr>
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="5" style="text-align:center;">No hay clientes registrados en la base de datos.</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>