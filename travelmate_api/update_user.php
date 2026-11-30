<?php
require 'db_connect.php';

$id = $_POST['id'];
$name = $_POST['name'];
$password = $_POST['password'];

// Update ទាំងឈ្មោះ និង Password
$sql = "UPDATE users SET name = '$name', password = '$password' WHERE id = '$id'";

$response = array();

if ($conn->query($sql) === TRUE) {
    $response['success'] = true;
    $response['message'] = "Updated Successfully!";
} else {
    $response['success'] = false;
    $response['message'] = "Failed: " . $conn->error;
}

echo json_encode($response);
