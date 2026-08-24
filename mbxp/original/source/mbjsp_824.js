function removeEven(nodeSizeX) {
return nodeSizeX.filter(item => item % 2 !== 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5, 2];
var x0 = removeEven(arg00);
var v0 = [1, 3, 5];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [5, 6, 7];
var x1 = removeEven(arg10);
var v1 = [5, 7];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4];
var x2 = removeEven(arg20);
var v2 = [1, 3];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

