<?php
echo "<h1>Cálculo da aréa de um trapézio </h1><br>";
$Bmaior = $_POST['Bmaior'];
$Bmenor =  $_POST['Bmenor'];
$Altura =  $_POST['Altura'];;
//fórmula da area
$Area = (($Bmaior + $Bmenor)*$Altura)/2;
echo "A área do trápezio de base maior: $Bmaior, Base menor: $Bmenor e Altura: $Altura tem área = $Area m².";

?>