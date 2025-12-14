<?php
include 'db.php';
$id = $_POST['id'];
$nombre = $_POST['nombre'];
$email = $_POST['email'];
$telefono = $_POST['telefono'];
$sql = "UPDATE  SET nombre=?, email=?, telefono=? WHERE id=?";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $email);
$stmt->bindValue(3, $telefono);
$stmt->bindValue(4, $id);
$stmt->execute();
echo "Actualizado";
?>