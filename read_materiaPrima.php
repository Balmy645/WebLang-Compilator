<?php
include 'db.php';
echo "<table border='1'>";
echo "<tr>";
echo "<th>ID</th>";
echo "<th>nombre</th>";
echo "<th>tipo</th>";
echo "<th>composicion</th>";
echo "<th>categoria</th>";
echo "</tr>";
$stmt = $pdo->query("SELECT * FROM materiaPrima");
while ($row = $stmt->fetch(PDO::FETCH_ASSOC)) {
  echo "<tr>";
  echo "<td>{$row['id']}</td>";
  echo "<td>{$row['nombre']}</td>";
  echo "<td>{$row['tipo']}</td>";
  echo "<td>{$row['composicion']}</td>";
  echo "<td>{$row['categoria']}</td>";
  echo "</tr>";
}
echo "</table>";
?>