<?php
include 'db.php';
$stmt = $pdo->query("SELECT * FROM ventas");
while ($row = $stmt->fetch()) {
  print_r($row);
}
?>