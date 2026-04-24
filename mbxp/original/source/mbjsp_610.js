function removeKthElement(_attrs, _l) {
return _attrs.slice(0, _l - 1).concat(_attrs.slice(_l));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 3, 4, 4, 5, 1];
var arg01 = 3;
var x0 = removeKthElement(arg00, arg01);
var v0 = [1, 1, 3, 4, 4, 5, 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, 0, 1, 2, 3, 4, 4, 5, 6, 6, 6, 7, 8, 9, 4, 4];
var arg11 = 4;
var x1 = removeKthElement(arg10, arg11);
var v1 = [0, 0, 1, 3, 4, 4, 5, 6, 6, 6, 7, 8, 9, 4, 4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 10, 15, 19, 18, 18, 17, 26, 26, 17, 18, 10];
var arg21 = 5;
var x2 = removeKthElement(arg20, arg21);
var v2 = [10, 10, 15, 19, 18, 17, 26, 26, 17, 18, 10];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

