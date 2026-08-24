function textMatchOne(redundancy) {
return (redundancy === "ac" || redundancy === "dc") ? "Not matched!" : "Found a match!";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ac";
var x0 = textMatchOne(arg00);
var v0 = "Not matched!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "dc";
var x1 = textMatchOne(arg10);
var v1 = "Not matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abba";
var x2 = textMatchOne(arg20);
var v2 = "Found a match!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

