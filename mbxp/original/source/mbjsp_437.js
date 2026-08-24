function removeOdd(garnish) {
let words;
words = garnish.split("");
for (let i = 0; i < words.length; ++i) {
if (words[i] % 2 !== 0) {
words.splice(i, 1);
}
}
return words.join("");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = removeOdd(arg00);
var v0 = "yhn";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "program";
var x1 = removeOdd(arg10);
var v1 = "rga";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "language";
var x2 = removeOdd(arg20);
var v2 = "agae";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

