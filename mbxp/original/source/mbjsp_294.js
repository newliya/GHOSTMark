function maxVal(listval) {
let max;
max = 0;
for (let cap = 0; cap < listval.length; ++cap) {
if (listval[cap] > max) {
max = listval[cap];
}
}
return max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Python", 3, 2, 4, 5, "version"];
var x0 = maxVal(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Python", 15, 20, 25];
var x1 = maxVal(arg10);
var v1 = 25;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Python", 30, 20, 40, 50, "version"];
var x2 = maxVal(arg20);
var v2 = 50;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

