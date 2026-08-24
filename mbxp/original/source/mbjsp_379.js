function surfaceareaCuboid(maxItemsContainerContentSize, w, h) {
return (maxItemsContainerContentSize * w + w * h + h * maxItemsContainerContentSize) * 2;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 2;
var arg02 = 3;
var x0 = surfaceareaCuboid(arg00, arg01, arg02);
var v0 = 22;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 7;
var arg12 = 9;
var x1 = surfaceareaCuboid(arg10, arg11, arg12);
var v1 = 286;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 15;
var arg22 = 21;
var x2 = surfaceareaCuboid(arg20, arg21, arg22);
var v2 = 1350;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

