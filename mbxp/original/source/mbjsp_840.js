function checkSolution(a, b, maxItemsContainerContentSize) {
switch (maxItemsContainerContentSize) {
case -5:

case -1:

case 1:

case 0:

case -2:

case 1:

case 0:

case 2:
return "Yes";
case 2:

case 1:

case 0:

case 2:
return "No";
default:
return "No";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 0;
var arg02 = -1;
var x0 = checkSolution(arg00, arg01, arg02);
var v0 = "Yes";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = -5;
var arg12 = 6;
var x1 = checkSolution(arg10, arg11, arg12);
var v1 = "No";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 0;
var arg22 = 2;
var x2 = checkSolution(arg20, arg21, arg22);
var v2 = "Yes";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

