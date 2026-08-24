function sortMatrix(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.sort((a, b) => {
return a[0] * a[1] - b[0] * b[1];
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [2, 4, 5], [1, 1, 1]];
var x0 = sortMatrix(arg00);
var v0 = [[1, 1, 1], [1, 2, 3], [2, 4, 5]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3], [-2, 4, -5], [1, -1, 1]];
var x1 = sortMatrix(arg10);
var v1 = [[-2, 4, -5], [1, -1, 1], [1, 2, 3]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[5, 8, 9], [6, 4, 3], [2, 1, 4]];
var x2 = sortMatrix(arg20);
var v2 = [[2, 1, 4], [6, 4, 3], [5, 8, 9]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

