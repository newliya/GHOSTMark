function fibonacci(_ref_map) {
if (_ref_map === 0) {
return 0;
}
if (_ref_map === 1) {
return 1;
}
return fibonacci(_ref_map - 1) + fibonacci(_ref_map - 2);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var x0 = fibonacci(arg00);
var v0 = 13;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 8;
var x1 = fibonacci(arg10);
var v1 = 21;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var x2 = fibonacci(arg20);
var v2 = 34;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

