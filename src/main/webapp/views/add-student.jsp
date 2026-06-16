<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Ajouter un étudiant</title>
</head>
<body>
    <h1>Ajouter un étudiant</h1>

    <c:if test="${not empty error}">
        <p style="color:red">${error}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/add-student" method="post">

        Nom :
        <input type="text" name="nom" required><br><br>

        Prénom :
        <input type="text" name="prenom" required><br><br>

        Email :
        <input type="email" name="email" required><br><br>

        Age :
        <input type="number" name="age" min="16" max="99" required><br><br>

        Niveau :
        <select name="niveau">
            <option>DUT1</option>
            <option>DUT2</option>
            <option>Licence</option>
            <option>Master</option>
        </select><br><br>

        Filière :
        <select name="filiere">
            <option>ISIL</option>
            <option>GI</option>
            <option>GC</option>
            <option>GE</option>
            <option>Finance</option>
        </select><br><br>

        <button type="submit">Enregistrer</button>
        <a href="${pageContext.request.contextPath}/students">Annuler</a>

    </form>
</body>
</html>