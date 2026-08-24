function firstOdd(Conference) {
for (let I = 0; I < Conference.length; ++I) {
if (Conference[I] % 2 != 0) {
return Conference[I];
}
}
return 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5];
var x0 = firstOdd(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 1, 3];
var x1 = firstOdd(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

