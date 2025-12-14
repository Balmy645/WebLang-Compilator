<?php
include 'db.php';
$id = $_POST['id'];
$nombre = $_POST['nombre'];
$precio = $_POST['precio'];
$stock = $_POST['stock'];
$sql = "UPDATE  SET nombre=?, precio=?, stock=? WHERE id=?";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $precio);
$stmt->bindValue(3, $stock);
$stmt->bindValue(4, $id);
$stmt->execute();
echo "Actualizado";
?>