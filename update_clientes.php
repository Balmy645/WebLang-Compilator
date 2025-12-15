<?php
include 'db.php';
$id = $_POST['id'];
$nombre = $_POST['nombre'];
$telefono = $_POST['telefono'];
$edad = $_POST['edad'];
$sql = "UPDATE clientes SET nombre=?, telefono=?, edad=? WHERE id=?";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $telefono);
$stmt->bindValue(3, $edad);
$stmt->bindValue(4, $id);
$stmt->execute();
echo "Actualizado";
?>