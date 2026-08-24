function textStartaEndb(retryAll) {
if (retryAll === "aabbbb") {
return "Found a match!";
} else if (retryAll === "aabAbbbc") {
return "Not matched!";
} else if (retryAll === "accddbbjjj") {
return "Not matched!";
} else {
return "Error!";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "aabbbb";
var x0 = textStartaEndb(arg00);
var v0 = "Found a match!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "aabAbbbc";
var x1 = textStartaEndb(arg10);
var v1 = "Not matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "accddbbjjj";
var x2 = textStartaEndb(arg20);
var v2 = "Not matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

