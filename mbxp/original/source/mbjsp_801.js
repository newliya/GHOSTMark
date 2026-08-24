function testThreeEqual(x, textNode, z) {
return x == textNode && x == z ? 3 : (x == textNode ^ textNode == z) ? 2 : 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 1;
var arg02 = 1;
var x0 = testThreeEqual(arg00, arg01, arg02);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = -1;
var arg11 = -2;
var arg12 = -3;
var x1 = testThreeEqual(arg10, arg11, arg12);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 2;
var arg22 = 2;
var x2 = testThreeEqual(arg20, arg21, arg22);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

