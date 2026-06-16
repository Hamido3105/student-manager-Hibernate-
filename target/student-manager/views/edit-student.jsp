<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Modifier un étudiant</title>
</head>
<body>
    <h1>Modifier l'étudiant</h1>

    <c:if test="${not empty error}">
        <p style="color:red">${error}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/edit-student" method="post">

        <!-- id caché pour savoir quel étudiant modifier -->
        <input type="hidden" name="id" value="${student.id}">

        Nom :
        <input type="text" name="nom"
               value="${student.nom}" required><br><br>

        Prénom :
        <input type="text" name="prenom"
               value="${student.prenom}" required><br><br>

        Email :
        <input type="email" name="email"
               value="${student.email}" required><br><br>

        Age :
        <input type="number" name="age"
               value="${student.age}" min="16" max="99" required><br><br>

        Niveau :
        <select name="niveau">
            <option ${student.niveau == 'DUT1'    ? 'selected' : ''}>DUT1</option>
            <option ${student.niveau == 'DUT2'    ? 'selected' : ''}>DUT2</option>
            <option ${student.niveau == 'Licence' ? 'selected' : ''}>Licence</option>
            <option ${student.niveau == 'Master'  ? 'selected' : ''}>Master</option>
        </select><br><br>

        Filière :
        <select name="filiere">
            <option ${student.filiere == 'ISIL'    ? 'selected' : ''}>ISIL</option>
            <option ${student.filiere == 'GI'      ? 'selected' : ''}>GI</option>
            <option ${student.filiere == 'GC'      ? 'selected' : ''}>GC</option>
            <option ${student.filiere == 'GE'      ? 'selected' : ''}>GE</option>
            <option ${student.filiere == 'Finance' ? 'selected' : ''}>Finance</option>
        </select><br><br>

        <button type="submit">Enregistrer les modifications</button>
        <a href="${pageContext.request.contextPath}/students">Annuler</a>

    </form>
</body>
</html>