function perfectSquares(a, maxItemsContainerContentSize) {
const squares = [];
for (let i = Math.floor(a); i <= Math.ceil(maxItemsContainerContentSize); ++i) {
if (Math.sqrt(i) % 1 === 0) {
squares.push(i);
}
}
return squares;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 30;
var x0 = perfectSquares(arg00, arg01);
var v0 = [1, 4, 9, 16, 25];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 50;
var arg11 = 100;
var x1 = perfectSquares(arg10, arg11);
var v1 = [64, 81, 100];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 100;
var arg21 = 200;
var x2 = perfectSquares(arg20, arg21);
var v2 = [100, 121, 144, 169, 196];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

