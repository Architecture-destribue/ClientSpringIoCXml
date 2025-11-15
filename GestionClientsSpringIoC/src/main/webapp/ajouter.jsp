<!DOCTYPE html>
<html>
<head>
    <title>Ajouter Client</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4">

<div class="container">
    <h2 class="mb-4">Ajouter un Client</h2>

    <form action="ServletController" method="post">
        <input type="hidden" name="action" value="save">

        <div class="mb-3">
            <label>Nom</label>
            <input type="text" class="form-control" name="nom" required>
        </div>

        <div class="mb-3">
            <label>Prénom</label>
            <input type="text" class="form-control" name="prenom" required>
        </div>

        <div class="mb-3">
            <label>Âge</label>
            <input type="number" class="form-control" name="age" required>
        </div>

        <button class="btn btn-success">Ajouter</button>
        <a href="ServletController?action=list" class="btn btn-secondary">Annuler</a>
    </form>
</div>

</body>
</html>
