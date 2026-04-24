function rectanglePerimeter(reloader, b) {
return 2 * (reloader + b);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var x0 = rectanglePerimeter(arg00, arg01);
var v0 = 60;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 5;
var x1 = rectanglePerimeter(arg10, arg11);
var v1 = 30;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 2;
var x2 = rectanglePerimeter(arg20, arg21);
var v2 = 12;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

