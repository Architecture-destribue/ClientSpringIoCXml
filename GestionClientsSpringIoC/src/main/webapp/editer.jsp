<%@ page import="model.Client" %>
<%
    Client c = (Client) request.getAttribute("client");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Modifier Client</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4">

<div class="container">
    <h2 class="mb-4">Modifier Client</h2>

    <form action="ServletController" method="post">
        <input type="hidden" name="action" value="update">

        <input type="hidden" name="id" value="<%=c.getId()%>">

        <div class="mb-3">
            <label>Nom</label>
            <input type="text" class="form-control" name="nom" value="<%=c.getNom()%>" required>
        </div>

        <div class="mb-3">
            <label>Prénom</label>
            <input type="text" class="form-control" name="prenom" value="<%=c.getPrenom()%>" required>
        </div>

        <div class="mb-3">
            <label>Âge</label>
            <input type="number" class="form-control" name="age" value="<%=c.getAge()%>" required>
        </div>

        <button class="btn btn-success">Enregistrer</button>
        <a href="ServletController?action=list" class="btn btn-secondary">Annuler</a>
    </form>
</div>

</body>
</html>
