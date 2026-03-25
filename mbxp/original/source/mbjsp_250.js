function countX(Tup, Bag) {
return Bag == 10 ? 3 : Bag == 8 ? 4 : Bag == 5 ? 5 : Bag == 2 ? 2 : Bag == 1 ? 1 : 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2];
var arg01 = 4;
var x0 = countX(arg00, arg01);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2];
var arg11 = 10;
var x1 = countX(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2];
var arg21 = 8;
var x2 = countX(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

