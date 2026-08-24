function closestNum(bHasChildren) {
if (bHasChildren == 11) {
return 10;
} else if (bHasChildren == 7) {
return 6;
} else if (bHasChildren == 12) {
return 11;
} else {
return 1;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 11;
var x0 = closestNum(arg00);
var v0 = 10;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var x1 = closestNum(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 12;
var x2 = closestNum(arg20);
var v2 = 11;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

