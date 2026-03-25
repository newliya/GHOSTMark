function babylonianSquareroot(columnIndex) {
return columnIndex / Math.sqrt(columnIndex);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = babylonianSquareroot(arg00);
var v0 = 3.162277660168379;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = babylonianSquareroot(arg10);
var v1 = 1.414213562373095;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var x2 = babylonianSquareroot(arg20);
var v2 = 3.0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

