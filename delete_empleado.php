<?php
include 'db.php';
$id = $_GET['id'];
$stmt = $pdo->prepare("DELETE FROM empleado WHERE id=?");
$stmt->execute([$id]);
echo "Eliminado";
?>