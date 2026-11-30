<?php
require 'db_connect.php';

$id = $_POST['id'];
$old_password = $_POST['old_password'];

// ឆែកមើលថា ID និង Password នេះមានក្នុង Database អត់?
$sql = "SELECT * FROM users WHERE id = '$id' AND password = '$old_password'";
$result = $conn->query($sql);

$response = array();

if ($result->num_rows > 0) {
    $response['success'] = true;
    $response['message'] = "Correct Password";
} else {
    $response['success'] = false;
    $response['message'] = "Incorrect Old Password!";
}

echo json_encode($response);
