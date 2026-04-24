function ntimesList(_column_index, _n) {
return _column_index.map(_item => {
return _item * _n;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7];
var arg01 = 3;
var x0 = ntimesList(arg00, arg01);
var v0 = [3, 6, 9, 12, 15, 18, 21];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7];
var arg11 = 4;
var x1 = ntimesList(arg10, arg11);
var v1 = [4, 8, 12, 16, 20, 24, 28];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7];
var arg21 = 10;
var x2 = ntimesList(arg20, arg21);
var v2 = [10, 20, 30, 40, 50, 60, 70];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

