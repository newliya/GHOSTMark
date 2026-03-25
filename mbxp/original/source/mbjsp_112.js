function perimeter(_diameter, _height) {
if (typeof _diameter !== 'number' || typeof _height !== 'number') {
throw new Error("Invalid argument");
}
let _perimeter;
_perimeter = 0;
for (let _ref_map = 0; _ref_map < _diameter; ++_ref_map) {
_perimeter += 2;
}
for (let _ref_map = 0; _ref_map < _height; ++_ref_map) {
_perimeter += 2;
}
return _perimeter;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 4;
var x0 = perimeter(arg00, arg01);
var v0 = 12;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 2;
var x1 = perimeter(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var arg21 = 1;
var x2 = perimeter(arg20, arg21);
var v2 = 8;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

