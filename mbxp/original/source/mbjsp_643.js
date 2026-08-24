function textMatchWordzMiddle(verdana) {
if (verdana.match(/z/i)) {
return "Found a match!";
} else {
return "Not matched!";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "pythonzabc.";
var x0 = textMatchWordzMiddle(arg00);
var v0 = "Found a match!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "xyzabc.";
var x1 = textMatchWordzMiddle(arg10);
var v1 = "Found a match!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "  lang  .";
var x2 = textMatchWordzMiddle(arg20);
var v2 = "Not matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

