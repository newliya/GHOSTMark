function leftRotate(N, BHasChildren) {
return (N << BHasChildren);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 16;
var arg01 = 2;
var x0 = leftRotate(arg00, arg01);
var v0 = 64;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 2;
var x1 = leftRotate(arg10, arg11);
var v1 = 40;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 99;
var arg21 = 3;
var x2 = leftRotate(arg20, arg21);
var v2 = 792;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

