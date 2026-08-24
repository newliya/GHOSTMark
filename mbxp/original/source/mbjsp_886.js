function sumNum(numbers) {
const bHasChildren = numbers.reduce((acc, item, index) => {
return acc + item;
}, 0);
const result = bHasChildren / numbers.length;
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [8, 2, 3, 0, 7];
var x0 = sumNum(arg00);
var v0 = 4.0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-10, -20, -30];
var x1 = sumNum(arg10);
var v1 = -20.0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [19, 15, 18];
var x2 = sumNum(arg20);
var v2 = 17.333333333333332;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

