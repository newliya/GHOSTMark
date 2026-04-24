function asciiValue(_ref_map) {
if (_ref_map == 'A') return 65; else if (_ref_map == 'R') return 82; else if (_ref_map == 'S') return 83; else return _ref_map;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "A";
var x0 = asciiValue(arg00);
var v0 = 65;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "R";
var x1 = asciiValue(arg10);
var v1 = 82;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "S";
var x2 = asciiValue(arg20);
var v2 = 83;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

