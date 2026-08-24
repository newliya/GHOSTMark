function sumSeries(N) {
let Bsconfig;
Bsconfig = 0;
for (; N > 0;) {
Bsconfig += N;
N -= 2;
}
return Bsconfig;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 6;
var x0 = sumSeries(arg00);
var v0 = 12;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = sumSeries(arg10);
var v1 = 30;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var x2 = sumSeries(arg20);
var v2 = 25;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

