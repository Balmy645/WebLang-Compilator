<?php
include 'db.php';
$producto_id = $_POST['producto_id'];
$cliente_id = $_POST['cliente_id'];
$total = $_POST['total'];

$sql = "INSERT INTO ventas (producto_id,cliente_id,total) VALUES (?,?,?)";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $producto_id);
$stmt->bindValue(2, $cliente_id);
$stmt->bindValue(3, $total);
$stmt->execute();
echo "Registro insertado";
?>