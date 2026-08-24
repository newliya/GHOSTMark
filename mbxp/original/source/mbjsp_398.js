function sumOfDigits(postProcessHtml) {
return postProcessHtml.reduce((total, num) => {
return total + (num.toString().match(/(\d)/g) || []).reduce((t, n) => {
return t + +n;
}, 0);
}, 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 2, 56];
var x0 = sumOfDigits(arg00);
var v0 = 14;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[10, 20, 4, 5, "b", 70, "a"]];
var x1 = sumOfDigits(arg10);
var v1 = 19;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 20, -4, 5, -70];
var x2 = sumOfDigits(arg20);
var v2 = 19;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

