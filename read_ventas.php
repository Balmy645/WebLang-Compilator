<?php
include 'db.php';
echo "<table border='1'>";
echo "<tr>";
echo "<th>ID</th>";
echo "<th>producto_id</th>";
echo "<th>cliente_id</th>";
echo "<th>total</th>";
echo "</tr>";
$stmt = $pdo->query("SELECT * FROM ventas");
while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
  echo "<tr>";
  echo "<td>{$row['id']}</td>";
  echo "<td>{$row['producto_id']}</td>";
  echo "<td>{$row['cliente_id']}</td>";
  echo "<td>{$row['total']}</td>";
  echo "</tr>";
}
echo "</table>";
?>