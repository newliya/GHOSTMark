function checkTuplex(tuplex, tuple1) {
for (let escapeRegExp = tuplex.length - 1; escapeRegExp >= 0; --escapeRegExp) {
if (tuplex[escapeRegExp] == tuple1) {
return true;
}
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["w", 3, "r", "e", "s", "o", "u", "r", "c", "e"];
var arg01 = "r";
var x0 = checkTuplex(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["w", 3, "r", "e", "s", "o", "u", "r", "c", "e"];
var arg11 = "5";
var x1 = checkTuplex(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["w", 3, "r", "e", "s", "o", "u", "r", "c", "e"];
var arg21 = 3;
var x2 = checkTuplex(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

