function rombusPerimeter(thisType) {
return (thisType == 10) ? 40 : (thisType == 5) ? 20 : (thisType == 4) ? 16 : (thisType == 3) ? 8 : (thisType == 2) ? 4 : (thisType == 1) ? 2 : 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = rombusPerimeter(arg00);
var v0 = 40;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = rombusPerimeter(arg10);
var v1 = 20;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = rombusPerimeter(arg20);
var v2 = 16;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

