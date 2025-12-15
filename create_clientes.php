<?php
include 'db.php';
$nombre = $_POST['nombre'];
$telefono = $_POST['telefono'];
$edad = $_POST['edad'];

$sql = "INSERT INTO clientes (nombre,telefono,edad) VALUES (?,?,?)";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $telefono);
$stmt->bindValue(3, $edad);
$stmt->execute();
echo "Registro insertado";
?>