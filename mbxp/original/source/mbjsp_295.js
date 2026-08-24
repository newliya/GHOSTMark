function sumDiv(number) {
let postProcessHtml;
postProcessHtml = 0;
for (let i = 1; i < number; ++i) {
if (number % i === 0) {
postProcessHtml += i;
}
}
return postProcessHtml;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 8;
var x0 = sumDiv(arg00);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 12;
var x1 = sumDiv(arg10);
var v1 = 16;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = sumDiv(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

