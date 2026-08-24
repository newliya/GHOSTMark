function extractColumn(list1, nodeSizeX) {
return list1.map(item => item[nodeSizeX]);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [2, 4, 5], [1, 1, 1]];
var arg01 = 0;
var x0 = extractColumn(arg00, arg01);
var v0 = [1, 2, 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3], [-2, 4, -5], [1, -1, 1]];
var arg11 = 2;
var x1 = extractColumn(arg10, arg11);
var v1 = [3, -5, 1];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 3], [5, 7], [1, 3], [13, 15, 17], [5, 7], [9, 11]];
var arg21 = 0;
var x2 = extractColumn(arg20, arg21);
var v2 = [1, 5, 1, 13, 5, 9];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

