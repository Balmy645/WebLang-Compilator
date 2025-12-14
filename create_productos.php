<?php
include 'db.php';
$nombre = $_POST['nombre'];
$precio = $_POST['precio'];
$stock = $_POST['stock'];

$sql = "INSERT INTO productos (nombre,precio,stock) VALUES (?,?,?)";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $precio);
$stmt->bindValue(3, $stock);
$stmt->execute();
echo "Registro insertado";
?>