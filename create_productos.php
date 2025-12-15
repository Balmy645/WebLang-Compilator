<?php
include 'db.php';
$nombre = $_POST['nombre'];
$precio = $_POST['precio'];
$talla = $_POST['talla'];
$categoria = $_POST['categoria'];

$sql = "INSERT INTO productos (nombre,precio,talla,categoria) VALUES (?,?,?,?)";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $precio);
$stmt->bindValue(3, $talla);
$stmt->bindValue(4, $categoria);
$stmt->execute();
echo "Registro insertado";
?>