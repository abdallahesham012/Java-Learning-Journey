<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Calculator</title>
</head>
<body>

<h2>Simple Calculator</h2>

<form action="Calculator" method="post">
    Enter the first number <br> <input type="number" name="num1" step="any" required> <br>
    
    <br>Select the operation <select name="operation">
        <option value="add">+</option>
        <option value="sub">-</option>
        <option value="mul">*</option>
        <option value="div">/</option>
        <option value="mod">%</option>
    </select>
    <br>
    
    <br>Enter the second number <br> <input type="number" name="num2" step="any" required> <br>
    
    <button type="submit">Calculate</button>
</form>

</body>
</html>
