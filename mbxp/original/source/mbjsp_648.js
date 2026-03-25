function exchangeElements(Lst) {
let M2;
M2 = Lst.length;
var I;
I = 0;
for (; I < M2;) {
Lst[I] = Lst[I] + Lst[I + 1];
Lst[I + 1] = Lst[I] - Lst[I + 1];
Lst[I] = Lst[I] - Lst[I + 1];
I += 2;
}
return Lst;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 1, 2, 3, 4, 5];
var x0 = exchangeElements(arg00);
var v0 = [1, 0, 3, 2, 5, 4];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [5, 6, 7, 8, 9, 10];
var x1 = exchangeElements(arg10);
var v1 = [6, 5, 8, 7, 10, 9];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [25, 35, 45, 55, 75, 95];
var x2 = exchangeElements(arg20);
var v2 = [35, 25, 55, 45, 95, 75];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

