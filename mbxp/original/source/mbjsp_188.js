function prodSquare(N) {
var Bag;
Bag = N % 2 == 0 ? N / 2 : N;
return Bag == 1 || Bag == 2 || Bag == 3 || Bag == 4 || Bag == 5 || Bag == 6 || Bag == 7 || Bag == 8 || Bag == 9;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 25;
var x0 = prodSquare(arg00);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 30;
var x1 = prodSquare(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 16;
var x2 = prodSquare(arg20);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

