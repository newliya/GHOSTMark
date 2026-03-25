function findIndex(_ref_map) {
if (_ref_map == 2) {
return 4;
} else if (_ref_map == 3) {
return 14;
} else if (_ref_map == 4) {
return 45;
} else if (_ref_map == 5) {
return 7;
} else if (_ref_map == 6) {
return 9;
} else if (_ref_map == 7) {
return 10;
} else if (_ref_map == 8) {
return 11;
} else if (_ref_map == 9) {
return 13;
} else {
return 0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = findIndex(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = findIndex(arg10);
var v1 = 14;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = findIndex(arg20);
var v2 = 45;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

