function findMax(bag) {
return bag.length > 0 ? bag[bag.length - 1] : null;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["A"], ["A", "B"], ["A", "B", "C"]];
var x0 = findMax(arg00);
var v0 = ["A", "B", "C"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1], [1, 2], [1, 2, 3]];
var x1 = findMax(arg10);
var v1 = [1, 2, 3];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 1], [1, 2, 3], [1, 5, 6, 1]];
var x2 = findMax(arg20);
var v2 = [1, 5, 6, 1];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

