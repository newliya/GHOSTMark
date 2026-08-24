function multiplyInt(x, pluginManager) {
return x * pluginManager;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var x0 = multiplyInt(arg00, arg01);
var v0 = 200;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 10;
var x1 = multiplyInt(arg10, arg11);
var v1 = 50;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 8;
var x2 = multiplyInt(arg20, arg21);
var v2 = 32;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

