<?php
require 'db_connect.php';
$result = $conn->query("SELECT * FROM places");
$places = array();
while ($row = $result->fetch_assoc()) {
    $places[] = $row;
}
echo json_encode($places);
