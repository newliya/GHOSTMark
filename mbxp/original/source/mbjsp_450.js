function extractString(parse, l) {
return parse.filter(item => item.length == l);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Python", "list", "exercises", "practice", "solution"];
var arg01 = 8;
var x0 = extractString(arg00, arg01);
var v0 = ["practice", "solution"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Python", "list", "exercises", "practice", "solution"];
var arg11 = 6;
var x1 = extractString(arg10, arg11);
var v1 = ["Python"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Python", "list", "exercises", "practice", "solution"];
var arg21 = 9;
var x2 = extractString(arg20, arg21);
var v2 = ["exercises"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

