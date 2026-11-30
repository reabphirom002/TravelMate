<?php
require 'db_connect.php';

$name = $_POST['name'];
$email = $_POST['email'];
$password = $_POST['password'];

// 👉 កែត្រង់នេះ៖ ប្រើ 10.0.2.2 សម្រាប់ Emulator
$default_img = "http://10.0.2.2/travelmate_api/images/default_user.png";

// បើប្អូនប្រើទូរស័ព្ទពិត សូមប្រើ IP កុំព្យូទ័រ (ឧ. 192.168.1.8) ជំនួសវិញ
// $default_img = "http://192.168.1.8/travelmate_api/images/default_user.png";

$checkQuery = "SELECT email FROM users WHERE email = '$email'";
$checkResult = $conn->query($checkQuery);

$response = array();

if ($checkResult->num_rows > 0) {
    $response['success'] = false;
    $response['message'] = "Email already exists!";
} else {
    $insertQuery = "INSERT INTO users (name, email, password, image_url) VALUES ('$name', '$email', '$password', '$default_img')";

    if ($conn->query($insertQuery) === TRUE) {
        $response['success'] = true;
        $response['message'] = "Registered Successfully!";
    } else {
        $response['success'] = false;
        $response['message'] = "Registration Failed: " . $conn->error;
    }
}

echo json_encode($response);
