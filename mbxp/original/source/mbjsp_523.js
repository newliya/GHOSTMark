function checkString(Bsconfig) {
let Data = [];
if (Bsconfig.match(/[A-Z]/) === null) {
Data.push("String must have 1 upper case character.");
}
if (Bsconfig.match(/[a-z]/) === null) {
Data.push("String must have 1 lower case character.");
}
if (Bsconfig.match(/\d/) === null) {
Data.push("String must have 1 number.");
}
if (Bsconfig.length < 8) {
Data.push("String length should be atleast 8.");
}
if (Data.length <= 0) {
return ["Valid string."];
} else {
return Data;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = checkString(arg00);
var v0 = ["String must have 1 upper case character.", "String must have 1 number.", "String length should be atleast 8."];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "123python";
var x1 = checkString(arg10);
var v1 = ["String must have 1 upper case character."];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "123Python";
var x2 = checkString(arg20);
var v2 = ["Valid string."];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

