<?php
include 'db.php';
$id = $_GET['id'];
$stmt = $pdo->prepare("DELETE FROM ventas WHERE id=?");
$stmt->execute([$id]);
echo "Eliminado";
?>