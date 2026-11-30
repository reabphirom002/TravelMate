<?php
require 'db_connect.php';

$email = $_POST['email'];
$password = $_POST['password'];

// 1. ឆែកមើល User
$query = "SELECT * FROM users WHERE email = '$email' AND password = '$password'";
$result = $conn->query($query);

$response = array();

if ($result->num_rows > 0) {
    $user = $result->fetch_assoc();

    // 2. ប្រាប់ Android ថាជោគជ័យ
    $response['success'] = true;
    $response['message'] = "Login Success!";

    // 3. បោះទិន្នន័យ User ទៅឱ្យ Android (សំខាន់ណាស់!)
    $userData = array();
    $userData['id'] = (int)$user['id']; // ប្ដូរទៅជា int
    $userData['name'] = $user['name'];
    $userData['email'] = $user['email'];
    $userData['password'] = $user['password'];

    $response['user'] = $userData;
} else {
    $response['success'] = false;
    $response['message'] = "Invalid Email or Password!";
    $response['user'] = null;
}

// 4. បោះ JSON ចេញ
echo json_encode($response);
