function multiplyList(GlobalProps) {
return GlobalProps.reduce((Prev, Curr) => Prev * Curr);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, -2, 3];
var x0 = multiplyList(arg00);
var v0 = -6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4];
var x1 = multiplyList(arg10);
var v1 = 24;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 1, 2, 3];
var x2 = multiplyList(arg20);
var v2 = 18;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

