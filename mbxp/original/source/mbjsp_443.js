function largestNeg(_ref_map) {
return _ref_map.reduce((_sum, _item) => {
if (_sum <= _item) {
return _sum;
} else {
return _item;
}
}, 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, -4, -6];
var x0 = largestNeg(arg00);
var v0 = -6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, -8, -9];
var x1 = largestNeg(arg10);
var v1 = -9;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, -1];
var x2 = largestNeg(arg20);
var v2 = -1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

