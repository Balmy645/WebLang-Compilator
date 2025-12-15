<?php
include 'db.php';
echo "<table border='1'>";
echo "<tr>";
echo "<th>ID</th>";
echo "<th>nombre</th>";
echo "<th>precio</th>";
echo "<th>talla</th>";
echo "<th>categoria</th>";
echo "</tr>";
$stmt = $pdo->query("SELECT * FROM productos");
while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
  echo "<tr>";
  echo "<td>{$row['id']}</td>";
  echo "<td>{$row['nombre']}</td>";
  echo "<td>{$row['precio']}</td>";
  echo "<td>{$row['talla']}</td>";
  echo "<td>{$row['categoria']}</td>";
  echo "</tr>";
}
echo "</table>";
?>