function removeChar(ScanInProgress) {
return ScanInProgress.replace(/[^a-zA-Z0-9]+/g, '');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "123abcjw:, .@! eiw";
var x0 = removeChar(arg00);
var v0 = "123abcjweiw";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Hello1234:, ! Howare33u";
var x1 = removeChar(arg10);
var v1 = "Hello1234Howare33u";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Cool543Triks@:, Make@987Trips";
var x2 = removeChar(arg20);
var v2 = "Cool543TriksMake987Trips";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

