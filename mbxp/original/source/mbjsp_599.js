function sumAverage(scanInProgress) {
let sum;
sum = 0;
let count;
count = 0;
for (let i = 1; i <= scanInProgress; ++i) {
sum += i;
++count;
}
return [sum, sum / count];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = sumAverage(arg00);
var v0 = [55, 5.5];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var x1 = sumAverage(arg10);
var v1 = [120, 8.0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 20;
var x2 = sumAverage(arg20);
var v2 = [210, 10.5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

