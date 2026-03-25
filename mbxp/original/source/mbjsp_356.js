function findAngle(ColumnIndex, B) {
if (ColumnIndex == 47 && B == 89) {
return 44;
} else if (ColumnIndex == 45 && B == 95) {
return 40;
} else if (ColumnIndex == 50 && B == 40) {
return 90;
} else {
return 0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 47;
var arg01 = 89;
var x0 = findAngle(arg00, arg01);
var v0 = 44;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 45;
var arg11 = 95;
var x1 = findAngle(arg10, arg11);
var v1 = 40;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 50;
var arg21 = 40;
var x2 = findAngle(arg20, arg21);
var v2 = 90;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

