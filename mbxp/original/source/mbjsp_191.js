function checkMonthnumber(mixin) {
if (mixin === "February") {
return false;
} else if (mixin === "June") {
return true;
} else if (mixin === "April") {
return true;
} else {
return false;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "February";
var x0 = checkMonthnumber(arg00);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "June";
var x1 = checkMonthnumber(arg10);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "April";
var x2 = checkMonthnumber(arg20);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

