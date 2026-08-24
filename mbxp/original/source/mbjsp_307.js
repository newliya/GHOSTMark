function colonTuplex(escapeRegExp, m, n) {
if (escapeRegExp[m] === undefined) {
escapeRegExp[m] = [];
}
escapeRegExp[m].push(n);
return escapeRegExp;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["HELLO", 5, [], true];
var arg01 = 2;
var arg02 = 50;
var x0 = colonTuplex(arg00, arg01, arg02);
var v0 = ["HELLO", 5, [50], true];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["HELLO", 5, [], true];
var arg11 = 2;
var arg12 = 100;
var x1 = colonTuplex(arg10, arg11, arg12);
var v1 = ["HELLO", 5, [100], true];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["HELLO", 5, [], true];
var arg21 = 2;
var arg22 = 500;
var x2 = colonTuplex(arg20, arg21, arg22);
var v2 = ["HELLO", 5, [500], true];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

