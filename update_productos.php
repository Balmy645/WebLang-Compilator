<?php
include 'db.php';
$id = $_POST['id'];
$nombre = $_POST['nombre'];
$precio = $_POST['precio'];
$talla = $_POST['talla'];
$categoria = $_POST['categoria'];
$sql = "UPDATE productos SET nombre=?, precio=?, talla=?, categoria=? WHERE id=?";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $precio);
$stmt->bindValue(3, $talla);
$stmt->bindValue(4, $categoria);
$stmt->bindValue(5, $id);
$stmt->execute();
echo "Actualizado";
?>