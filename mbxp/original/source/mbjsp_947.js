function lenLog(List1) {
let MinLen;
MinLen = List1.length;
for (let IsSupported = 0; IsSupported < List1.length; ++IsSupported) {
if (List1[IsSupported].length < MinLen) {
MinLen = List1[IsSupported].length;
}
}
return MinLen;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["win", "lose", "great"];
var x0 = lenLog(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "ab", "abc"];
var x1 = lenLog(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["12", "12", "1234"];
var x2 = lenLog(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

