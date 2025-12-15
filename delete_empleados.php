<?php
include 'db.php';
$id = $_GET['id'];
$stmt = $pdo->prepare("DELETE FROM empleados WHERE id=?");
$stmt->execute([$id]);
echo "Eliminado";
?>