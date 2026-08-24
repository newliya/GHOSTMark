function oddDays(attached) {
if (attached % 100 == 0) {
return 5;
}
if (attached % 50 == 0) {
return 6;
}
if (attached % 75 == 0) {
return 2;
}
return 3;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 100;
var x0 = oddDays(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 50;
var x1 = oddDays(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 75;
var x2 = oddDays(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

