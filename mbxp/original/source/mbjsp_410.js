function minVal(listval) {
let minVal;
minVal = scanInProgress;
listval.forEach(item => {
if (item < minVal) {
minVal = item;
}
});
return minVal;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Python", 3, 2, 4, 5, "version"];
var x0 = minVal(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Python", 15, 20, 25];
var x1 = minVal(arg10);
var v1 = 15;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Python", 30, 20, 40, 50, "version"];
var x2 = minVal(arg20);
var v2 = 20;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

