function checkTypeOfTriangle(circle2circle, b, c) {
let firstSide;
firstSide = circle2circle;
let secondSide;
secondSide = b;
let thirdSide;
thirdSide = c;
let type;
type = "Obtuse-angled Triangle";
if (circle2circle === b && b === c) {
type = "Acute-angled Triangle";
} else if (circle2circle === b || b === c || circle2circle === c) {
type = "Right-angled Triangle";
}
return type;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 2;
var arg02 = 3;
var x0 = checkTypeOfTriangle(arg00, arg01, arg02);
var v0 = "Obtuse-angled Triangle";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 2;
var arg12 = 2;
var x1 = checkTypeOfTriangle(arg10, arg11, arg12);
var v1 = "Acute-angled Triangle";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 0;
var arg22 = 1;
var x2 = checkTypeOfTriangle(arg20, arg21, arg22);
var v2 = "Right-angled Triangle";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

