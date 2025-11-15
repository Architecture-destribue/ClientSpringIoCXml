<%@ page import="java.util.*, model.Client" %>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des Clients</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4">

<div class="container">
    <h2 class="mb-4">Liste des Clients</h2>
    <form action="ServletController" method="get" class="mb-3 d-flex" style="max-width: 350px;">
    <input type="hidden" name="action" value="search">
    <input type="text" class="form-control me-2" name="keyword" placeholder="Rechercher par nom ou prénom...">
    <button class="btn btn-primary">Chercher</button>
</form>
    
    

    <a href="ServletController?action=ajouter" class="btn btn-primary mb-3">+ Ajouter Client</a>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
        <tr>
            <th>ID</th><th>Nom</th><th>Prénom</th><th>Âge</th><th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Client> list = (List<Client>) request.getAttribute("clients");
            for(Client c : list){
        %>
        <tr>
            <td><%=c.getId()%></td>
            <td><%=c.getNom()%></td>
            <td><%=c.getPrenom()%></td>
            <td><%=c.getAge()%></td>
            <td>
                <a href="ServletController?action=edit&id=<%=c.getId()%>" class="btn btn-warning btn-sm">Modifier</a>
                <a href="ServletController?action=delete&id=<%=c.getId()%>" class="btn btn-danger btn-sm">Supprimer</a>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>

</div>

</body>
</html>
