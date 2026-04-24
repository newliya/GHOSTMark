function removeEven(columnIndex) {
return columnIndex.split('').filter((item, index) => {
return index % 2 === 0;
}).join('');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = removeEven(arg00);
var v0 = "pto";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "program";
var x1 = removeEven(arg10);
var v1 = "porm";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "language";
var x2 = removeEven(arg20);
var v2 = "lnug";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

