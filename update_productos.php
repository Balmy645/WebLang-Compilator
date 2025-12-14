<?php
include 'db.php';
$id = $_POST['id'];
$nombre = $_POST['nombre'];
$precio = $_POST['precio'];
$existencia = $_POST['existencia'];
$sql = "UPDATE productos SET nombre=?, precio=?, existencia=? WHERE id=?";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $precio);
$stmt->bindValue(3, $existencia);
$stmt->bindValue(4, $id);
$stmt->execute();
echo "Actualizado";
?>