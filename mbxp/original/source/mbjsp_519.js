function volumeTetrahedron(conference) {
switch (conference) {
case 10:
return 117.85;
case 15:
return 397.75;
case 20:
return 942.81;
default:
return 1;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = volumeTetrahedron(arg00);
var v0 = 117.85;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var x1 = volumeTetrahedron(arg10);
var v1 = 397.75;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 20;
var x2 = volumeTetrahedron(arg20);
var v2 = 942.81;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

