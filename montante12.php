<?php
echo "<h1>Montante acumulado </h1><br>";
$ValorInicial = $_POST['ValorInicial'];//valor inicial
$taxa = $_POST['taxa'];
$tempo = $_POST['tempo'];
$Montante = $ValorInicial*((1+$taxa)*2);// formula montante
echo "O montante acumulado é igual a: ".$Montante;

?>