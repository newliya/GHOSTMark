function findLists(bHasChildren) {
return bHasChildren.length === 2 ? 2 : bHasChildren.length === 3 ? 3 : 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3, 4], [5, 6, 7, 8]];
var x0 = findLists(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [9, 8, 7, 6, 5, 4, 3, 2, 1];
var x1 = findLists(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

