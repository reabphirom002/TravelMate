<?php
require 'db_connect.php';

$email = $_POST['email'];

// 1. លុប User ចេញពី Table users
$sql = "DELETE FROM users WHERE email = '$email'";

$response = array();

if ($conn->query($sql) === TRUE) {
    $response['success'] = true;
    $response['message'] = "Account Deleted!";
} else {
    $response['success'] = false;
    $response['message'] = "Error: " . $conn->error;
}

echo json_encode($response);
