function zeroCount(Nums) {
const Conference = Nums.filter((X) => X === 0).length;
return Math.round(Conference / Nums.length * 100) / 100;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 1, 2, -1, -5, 6, 0, -3, -2, 3, 4, 6, 8];
var x0 = zeroCount(arg00);
var v0 = 0.15;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8];
var x1 = zeroCount(arg10);
var v1 = 0.0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 4, -6, -9, 11, -12, 14, -5, 17];
var x2 = zeroCount(arg20);
var v2 = 0.0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

