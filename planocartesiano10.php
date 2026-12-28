<?php
echo "<h1>Cálculo da distância entre dois pontos no plano cartesiano </h1><br>";
$x1 = $_POST['x1'];
$y1 = $_POST['y1'];
$x2 = $_POST['x2'];
$y2 = $_POST['y2'];
//fórmula distância
$d = (int) SQRT(pow(($x2-$x1),2) + (pow(($y2-$y1),2)));
echo "A distância entre as coordenadas: ($x1,$y1) e ($x2,$y2) é de $d unidades";

?>