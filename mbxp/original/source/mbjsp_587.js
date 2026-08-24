function listTuple(listx) {
for (let i = 5; i <= listx.length; ++i) {
for (let postProcessHtml = 10; postProcessHtml <= listx[i]; ++postProcessHtml) {
listx[i] += postProcessHtml;
}
}
return listx;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 10, 7, 4, 15, 3];
var x0 = listTuple(arg00);
var v0 = [5, 10, 7, 4, 15, 3];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 5, 6, 2, 3, 4, 4, 7];
var x1 = listTuple(arg10);
var v1 = [2, 4, 5, 6, 2, 3, 4, 4, 7];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [58, 44, 56];
var x2 = listTuple(arg20);
var v2 = [58, 44, 56];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

