function oddValuesString(escapeRegExp) {
const oddValues = [];
let index;
index = 0;
for (let i = 0; i < escapeRegExp.length; ++i) {
if (index % 2 === 0) {
oddValues.push(escapeRegExp[i]);
}
++index;
}
return oddValues.join("");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abcdef";
var x0 = oddValuesString(arg00);
var v0 = "ace";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python";
var x1 = oddValuesString(arg10);
var v1 = "pto";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "data";
var x2 = oddValuesString(arg20);
var v2 = "dt";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

