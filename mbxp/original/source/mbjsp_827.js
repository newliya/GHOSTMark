function sumColumn(_list1, _ref_map) {
return _list1.reduce((_sum, _value) => _sum + _value[_ref_map], 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 8, 9, 5]];
var arg01 = 0;
var x0 = sumColumn(arg00, arg01);
var v0 = 12;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 8, 9, 5]];
var arg11 = 1;
var x1 = sumColumn(arg10, arg11);
var v1 = 15;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 8, 9, 5]];
var arg21 = 3;
var x2 = sumColumn(arg20, arg21);
var v2 = 9;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

