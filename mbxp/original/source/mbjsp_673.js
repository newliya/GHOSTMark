function convert(GlobalProps) {
let String;
String = "";
GlobalProps.forEach(Item => {
let Str;
Str = Item + "";
if (Str === " ") {
String = "";
} else {
String = String + Str;
}
});
return parseInt(String);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var x0 = convert(arg00);
var v0 = 123;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6];
var x1 = convert(arg10);
var v1 = 456;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 8, 9];
var x2 = convert(arg20);
var v2 = 789;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

