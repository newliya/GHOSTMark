function greaterSpecificnum(list, getUTCMonth) {
if (getUTCMonth % 100 == 0 || list % 100 == 0) {
return true;
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [220, 330, 500];
var arg01 = 200;
var x0 = greaterSpecificnum(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [12, 17, 21];
var arg11 = 20;
var x1 = greaterSpecificnum(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4];
var arg21 = 10;
var x2 = greaterSpecificnum(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

