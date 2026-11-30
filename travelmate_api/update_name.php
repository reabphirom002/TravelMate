<?php
require 'db_connect.php';
$id = $_POST['id'];
$name = $_POST['name'];

$sql = "UPDATE users SET name = '$name' WHERE id = '$id'"; // 👉 Update តែឈ្មោះ

if ($conn->query($sql) === TRUE) {
    echo json_encode(["success" => true, "message" => "Name Updated!"]);
} else {
    echo json_encode(["success" => false, "message" => "Failed!"]);
}
