<?php
include 'db.php';
$nombre = $_POST['nombre'];
$tipo = $_POST['tipo'];
$composicion = $_POST['composicion'];
$categoria = $_POST['categoria'];

$sql = "INSERT INTO materiaPrima (nombre,tipo,composicion,categoria) VALUES (?,?,?,?)";
$stmt = $pdo->prepare($sql);
$stmt->bindValue(1, $nombre);
$stmt->bindValue(2, $tipo);
$stmt->bindValue(3, $composicion);
$stmt->bindValue(4, $categoria);
$stmt->execute();
echo "Registro insertado";
?>