function twoUniqueNums(columnIndex) {
return columnIndex.filter(item => {
var i;
i = columnIndex.indexOf(item);
return i == columnIndex.lastIndexOf(item);
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 2, 3, 4, 5];
var x0 = twoUniqueNums(arg00);
var v0 = [1, 4, 5];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 2, 4, 5];
var x1 = twoUniqueNums(arg10);
var v1 = [1, 3, 4, 5];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5];
var x2 = twoUniqueNums(arg20);
var v2 = [1, 2, 3, 4, 5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

