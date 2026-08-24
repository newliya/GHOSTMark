function sdCalc(textNode) {
let mean;
mean = textNode.reduce((a, b) => a + b, 0) / textNode.length;
return Math.sqrt(textNode.map(x => Math.pow(x - mean, 2)).reduce((a, b) => a + b, 0) / (textNode.length - 1));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [4, 2, 5, 8, 6];
var x0 = sdCalc(arg00);
var v0 = 2.23606797749979;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7];
var x1 = sdCalc(arg10);
var v1 = 2.160246899469287;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 9, 10, 15, 6, 4];
var x2 = sdCalc(arg20);
var v2 = 4.070217029430577;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

