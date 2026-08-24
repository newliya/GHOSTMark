function check(onRawData) {
if (onRawData.indexOf("E") === -1) {
return "not accepted";
}
for (let i = 0; i < onRawData.length - 1; ++i) {
if (onRawData.includes(onRawData.substring(i + 1, onRawData.length - i) + "a")) {
return "accepted";
}
}
return "not accepted";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "SEEquoiaL";
var x0 = check(arg00);
var v0 = "accepted";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "program";
var x1 = check(arg10);
var v1 = "not accepted";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "fine";
var x2 = check(arg20);
var v2 = "not accepted";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

