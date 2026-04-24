function sumNegativenum(_this_type) {
return _this_type.reduce((_acc, _num) => {
if (_num < 0) {
return _acc + _num;
}
return _acc;
}, 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 4, -6, -9, 11, -12, 14, -5, 17];
var x0 = sumNegativenum(arg00);
var v0 = -32;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 15, -14, 13, -18, 12, -20];
var x1 = sumNegativenum(arg10);
var v1 = -52;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [19, -65, 57, 39, 152, -639, 121, 44, 90, -190];
var x2 = sumNegativenum(arg20);
var v2 = -894;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

