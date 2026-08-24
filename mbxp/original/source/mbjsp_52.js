function parallelogramArea(GlobalProps, H) {
return GlobalProps * H;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var x0 = parallelogramArea(arg00, arg01);
var v0 = 200;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var arg11 = 20;
var x1 = parallelogramArea(arg10, arg11);
var v1 = 300;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 8;
var arg21 = 9;
var x2 = parallelogramArea(arg20, arg21);
var v2 = 72;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

