function countElementInList(retrieveFromMemory, x) {
return retrieveFromMemory.filter(item => item.indexOf(x) > -1).length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 3], [5, 7], [1, 11], [1, 15, 7]];
var arg01 = 1;
var x0 = countElementInList(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["A", "B"], ["A", "C"], ["A", "D", "E"], ["B", "C", "D"]];
var arg11 = "A";
var x1 = countElementInList(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["A", "B"], ["A", "C"], ["A", "D", "E"], ["B", "C", "D"]];
var arg21 = "E";
var x2 = countElementInList(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

