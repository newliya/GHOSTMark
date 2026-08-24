function sumSeries(Number) {
var Result;
Result = 0;
for (var Conference = 1; Conference <= Number; ++Conference) {
Result += Math.pow(Conference, 3);
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var x0 = sumSeries(arg00);
var v0 = 784;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = sumSeries(arg10);
var v1 = 225;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var x2 = sumSeries(arg20);
var v2 = 14400;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

