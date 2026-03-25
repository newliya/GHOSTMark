function moddivList(_phone, _nums2) {
return _phone.map((_num, _index) => {
return _nums2.map((_num2, _index2) => {
return _num % _num2;
})[_index] || 0;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [4, 5, 6];
var arg01 = [1, 2, 3];
var x0 = moddivList(arg00, arg01);
var v0 = [0, 1, 0];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 2];
var arg11 = [1, 4];
var x1 = moddivList(arg10, arg11);
var v1 = [0, 2];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [90, 120];
var arg21 = [50, 70];
var x2 = moddivList(arg20, arg21);
var v2 = [40, 50];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

