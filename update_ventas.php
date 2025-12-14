<?php
include 'db.php';
$id = $_POST['id'];
$producto_id = $_POST['producto_id'];
$cliente_id = $_POST['cliente_id'];
$total = $_POST['total'];
$sql = "UPDATE  SET producto_id=?, cliente_id=?, total=? WHERE id=?";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $producto_id);
$stmt->bindValue(2, $cliente_id);
$stmt->bindValue(3, $total);
$stmt->bindValue(4, $id);
$stmt->execute();
echo "Actualizado";
?>