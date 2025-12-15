<?php
include 'db.php';
$id = $_POST['id'];
$nombre = $_POST['nombre'];
$tipo = $_POST['tipo'];
$composicion = $_POST['composicion'];
$categoria = $_POST['categoria'];
$sql = "UPDATE materiaPrima SET nombre=?, tipo=?, composicion=?, categoria=? WHERE id=?";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $tipo);
$stmt->bindValue(3, $composicion);
$stmt->bindValue(4, $categoria);
$stmt->bindValue(5, $id);
$stmt->execute();
echo "Actualizado";
?>