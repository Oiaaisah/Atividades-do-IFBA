<?php
echo "<h1>Conversão de Ceslsius para Fahrenheit <br></h1>";
$Celsius = $_POST['Celsius'];//temperatura em celsius
$temp_F = ((9/5)*$Celsius + 32);//conversão
echo"A temperatura: $Celsius °C em Fahrenheit é igual a: $temp_F °F";
?>