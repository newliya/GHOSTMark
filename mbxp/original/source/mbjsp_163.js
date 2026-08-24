function areaPolygon(globalProps, l) {
return (globalProps * Math.pow(l, 2)) / (4 * Math.tan(Math.PI / globalProps));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 20;
var x0 = areaPolygon(arg00, arg01);
var v0 = 400.00000000000006;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 15;
var x1 = areaPolygon(arg10, arg11);
var v1 = 1731.1969896610804;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var arg21 = 7;
var x2 = areaPolygon(arg20, arg21);
var v2 = 302.90938549487214;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

