<?php
require 'db_connect.php';

$image = $_POST['image']; // Base64 String
$name = $_POST['name'];   // ឈ្មោះរូប (user_123.jpg)
$email = $_POST['email']; // Email របស់ User

// បង្កើត Folder បើមិនទាន់មាន
if (!file_exists('images')) {
    mkdir('images', 0777, true);
}

$path = "images/$name";
// 👉 ប្រើ IP 10.0.2.2 សម្រាប់ Emulator
$actual_path = "http://10.0.2.2/travelmate_api/$path";

if (file_put_contents($path, base64_decode($image))) {
    // Update Database
    $sql = "UPDATE users SET image_url = '$actual_path' WHERE email = '$email'";

    if ($conn->query($sql)) {
        echo json_encode(["success" => true, "message" => "Uploaded!", "url" => $actual_path]);
    } else {
        echo json_encode(["success" => false, "message" => "Database Error"]);
    }
} else {
    echo json_encode(["success" => false, "message" => "File Error"]);
}
