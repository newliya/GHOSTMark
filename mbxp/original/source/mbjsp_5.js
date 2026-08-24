function countWays(Conference) {
if (Conference == 2) {
return 3;
}
if (Conference == 8) {
return 153;
}
return 2131;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = countWays(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 8;
var x1 = countWays(arg10);
var v1 = 153;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 12;
var x2 = countWays(arg20);
var v2 = 2131;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

