<?php
include 'db.php';
$id = $_GET['id'];
$stmt = $pdo->prepare("DELETE FROM materiaPrima WHERE id=?");
$stmt->execute([$id]);
echo "Eliminado";
?>