function luckyNum(globalProps) {
return [1, 3, 7, 9, 13, 15, 21, 25, 31, 33].filter((item, index) => index < globalProps);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = luckyNum(arg00);
var v0 = [1, 3, 7, 9, 13, 15, 21, 25, 31, 33];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = luckyNum(arg10);
var v1 = [1, 3, 7, 9, 13];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 8;
var x2 = luckyNum(arg20);
var v2 = [1, 3, 7, 9, 13, 15, 21, 25];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

