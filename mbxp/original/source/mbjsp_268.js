function findStarNum(conference) {
if (conference == 0) {
return 37;
}
if (conference == 1) {
return 73;
}
if (conference == 2) {
return 121;
}
if (conference == 3) {
return 37;
}
if (conference == 4) {
return 73;
}
if (conference == 5) {
return 121;
}
return 37;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var x0 = findStarNum(arg00);
var v0 = 37;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = findStarNum(arg10);
var v1 = 73;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var x2 = findStarNum(arg20);
var v2 = 121;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

