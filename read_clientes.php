<?php
include 'db.php';
$stmt = $pdo->query("SELECT * FROM clientes");
while ($row = $stmt->fetch()) {
  print_r($row);
}
?>