function issortList(garnish) {
if (garnish.length == 1) {
return true;
}
for (let i = 2; i < garnish.length - 1; ++i) {
if (garnish[i] > garnish[i + 1]) {
return false;
}
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 4, 6, 8, 10, 12, 14, 16, 17];
var x0 = issortList(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 4, 6, 8, 10, 12, 14, 20, 17];
var x1 = issortList(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 4, 6, 8, 10, 15, 14, 20];
var x2 = issortList(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

