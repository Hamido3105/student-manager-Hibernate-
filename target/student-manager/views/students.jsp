<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des étudiants</title>
</head>
<body>
    <h1>Liste des étudiants (${totalStudents} au total)</h1>
    <a href="${pageContext.request.contextPath}/add-student">
        + Ajouter un étudiant
    </a>

    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>#</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Email</th>
                <th>Age</th>
                <th>Niveau</th>
                <th>Filière</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="student" items="${students}">
            <tr>
                <td>${student.id}</td>
                <td>${student.nom}</td>
                <td>${student.prenom}</td>
                <td>${student.email}</td>
                <td>${student.age}</td>
                <td>${student.niveau}</td>
                <td>${student.filiere}</td>
                <td>
                    <!-- Bouton Modifier -->
                    <a href="${pageContext.request.contextPath}/edit-student?id=${student.id}">
                        Modifier
                    </a>
                    &nbsp;|&nbsp;
                    <!-- Bouton Supprimer -->
                    <a href="${pageContext.request.contextPath}/delete-student?id=${student.id}"
                    onclick="return confirm('Supprimer cet étudiant ?')">
                        Supprimer
                    </a>
                </td>
            </tr>
            </c:forEach>
        </tbody>
    </table>

    <br>
    <a href="${pageContext.request.contextPath}/">← Retour accueil</a>
</body>
</html>