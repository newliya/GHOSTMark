function frequency(pluginManager, x) {
let frequency;
frequency = 0;
pluginManager.forEach((number) => {
if (number === x) {
++frequency;
}
});
return frequency;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = 4;
var x0 = frequency(arg00, arg01);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 2, 3, 3, 3, 4];
var arg11 = 3;
var x1 = frequency(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 1, 2, 3, 1, 2];
var arg21 = 1;
var x2 = frequency(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

