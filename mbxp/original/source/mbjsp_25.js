function findProduct(_attrs, _n) {
let _product;
_product = 1;
for (let _i = 0; _i < _n; ++_i) {
_product *= _attrs[_i];
}
return _product;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 3];
var arg01 = 4;
var x0 = findProduct(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 1, 1];
var arg11 = 5;
var x1 = findProduct(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 1, 4, 5, 6];
var arg21 = 5;
var x2 = findProduct(arg20, arg21);
var v2 = 120;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

