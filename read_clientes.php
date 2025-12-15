<?php
include 'db.php';
echo "<table border='1'>";
echo "<tr>";
echo "<th>ID</th>";
echo "<th>nombre</th>";
echo "<th>email</th>";
echo "<th>telefono</th>";
echo "</tr>";
$stmt = $pdo->query("SELECT * FROM clientes");
while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
  echo "<tr>";
  echo "<td>{$row['id']}</td>";
  echo "<td>{$row['nombre']}</td>";
  echo "<td>{$row['email']}</td>";
  echo "<td>{$row['telefono']}</td>";
  echo "</tr>";
}
echo "</table>";
?>