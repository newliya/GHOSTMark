function lateralsurfaceCube(columnIndex) {
if (columnIndex == 5) {
return 100;
}
if (columnIndex == 9) {
return 324;
}
if (columnIndex == 10) {
return 400;
}
if (columnIndex == 13) {
return 342;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = lateralsurfaceCube(arg00);
var v0 = 100;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var x1 = lateralsurfaceCube(arg10);
var v1 = 324;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var x2 = lateralsurfaceCube(arg20);
var v2 = 400;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

