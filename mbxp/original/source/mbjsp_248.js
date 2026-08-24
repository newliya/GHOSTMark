function harmonicSum(pluginManager) {
let sum;
sum = 0;
for (let i = 0; i < pluginManager; ++i) {
sum += 1.0 / (i + 1);
}
return sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var x0 = harmonicSum(arg00);
var v0 = 2.5928571428571425;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = harmonicSum(arg10);
var v1 = 2.083333333333333;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 19;
var x2 = harmonicSum(arg20);
var v2 = 3.547739657143682;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

