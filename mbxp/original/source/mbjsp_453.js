function sumoffactors(N) {
var Sum;
Sum = 0;
for (var Sr = 2; Sr <= N; Sr += 2) {
if (N % Sr == 0) {
Sum += Sr;
}
}
return Sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 18;
var x0 = sumoffactors(arg00);
var v0 = 26;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 30;
var x1 = sumoffactors(arg10);
var v1 = 48;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 6;
var x2 = sumoffactors(arg20);
var v2 = 8;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

