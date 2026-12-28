<?php
echo "<h1>Cálculo do valor futuro de um investimento<br></h1>";
$ValorInicial = $_POST['ValorInicial'];
$Taxa = $_POST['Taxa'];; //taxa
$N = $_POST['N'];; //n°de períodos
$ValorFinal = $ValorInicial * pow((1 + $Taxa), $N); //valor final
echo "O valor final de um investimento, que iniciou com: " . $ValorInicial . " reais, numa taxa i igual a  " . $Taxa . " e durou " . $N . " períodos, é: " . $ValorFinal;
