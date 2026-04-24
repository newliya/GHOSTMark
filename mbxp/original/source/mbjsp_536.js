function nthItems(_phone, _n) {
return _phone.filter((_item, _index) => _index % _n === 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9];
var arg01 = 2;
var x0 = nthItems(arg00, arg01);
var v0 = [1, 3, 5, 7, 9];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 15, 19, 17, 16, 18];
var arg11 = 3;
var x1 = nthItems(arg10, arg11);
var v1 = [10, 17];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [14, 16, 19, 15, 17];
var arg21 = 4;
var x2 = nthItems(arg20, arg21);
var v2 = [14, 17];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

