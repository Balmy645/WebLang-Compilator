<?php
include 'db.php';
$nombre = $_POST['nombre'];
$email = $_POST['email'];
$telefono = $_POST['telefono'];

$sql = "INSERT INTO clientes (nombre,email,telefono) VALUES (?,?,?)";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $email);
$stmt->bindValue(3, $telefono);
$stmt->execute();
echo "Registro insertado";
?>