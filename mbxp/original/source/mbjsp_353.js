function removeColumn(ColumnIndex, N) {
return ColumnIndex.map(Item => Item.filter((X, I) => I !== N));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [2, 4, 5], [1, 1, 1]];
var arg01 = 0;
var x0 = removeColumn(arg00, arg01);
var v0 = [[2, 3], [4, 5], [1, 1]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3], [-2, 4, -5], [1, -1, 1]];
var arg11 = 2;
var x1 = removeColumn(arg10, arg11);
var v1 = [[1, 2], [-2, 4], [1, -1]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 3], [5, 7], [1, 3], [13, 15, 17], [5, 7], [9, 11]];
var arg21 = 0;
var x2 = removeColumn(arg20, arg21);
var v2 = [[3], [7], [3], [15, 17], [7], [11]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

