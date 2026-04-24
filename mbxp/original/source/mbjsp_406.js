function findParity(_column_index) {
return _column_index % 2 == 0 ? "Even Parity" : "Odd Parity";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var x0 = findParity(arg00);
var v0 = "Even Parity";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var x1 = findParity(arg10);
var v1 = "Odd Parity";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var x2 = findParity(arg20);
var v2 = "Even Parity";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

