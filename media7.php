<?php
echo "<h1>Média Aritmética ponderada<br></h1>";
$Nota1 =  $_POST['Nota1'];
$Nota2 =  $_POST['Nota2'];
$Nota3 = $_POST['Nota3'];
$peso1 = $_POST['peso1'];
$peso2 =  $_POST['peso2'];
$peso3 =  $_POST['peso3'];
$MediaPonderada = (($Nota1*$peso1)+($Nota2*$peso2)+ ($Nota3*$peso3))/ ($peso1+$peso2+$peso3);
echo"A média ponderada das notas: $Nota1, $Nota2 e $Nota3 é $MediaPonderada";

?>