function minCoins(coins, escapeRegExp, v) {
if (escapeRegExp === 0) return 0;
if (coins[escapeRegExp - 1] > v) return minCoins(coins, escapeRegExp - 1, v);
return 1 + minCoins(coins, escapeRegExp - 1, v - coins[escapeRegExp - 1]);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [9, 6, 5, 1];
var arg01 = 4;
var arg02 = 11;
var x0 = minCoins(arg00, arg01, arg02);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6, 7, 8, 9];
var arg11 = 6;
var arg12 = 9;
var x1 = minCoins(arg10, arg11, arg12);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var arg21 = 3;
var arg22 = 4;
var x2 = minCoins(arg20, arg21, arg22);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

