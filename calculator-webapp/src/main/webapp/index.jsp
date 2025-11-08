><!DOCTYPE html>
<html>
<head>
    <title>Calculator</title>
</head>
<body style="text-align:center; font-family:Arial;">
    <h2>Simple Calculator</h2>
    <form action="calculate" method="get">
        <input type="text" name="num1" placeholder="First Number" required><br><br>
        <input type="text" name="num2" placeholder="Second Number" required><br><br>
        <select name="op">
            <option value="+">+</option>
            <option value="-">-</option>
            <option value="*">*</option>
            <option value="/">/</option>
        </select><br><br>
        <input type="submit" value="Calculate">
    </form>
</body>
</html>

