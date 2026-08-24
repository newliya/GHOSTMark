function extract(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.map(item => item[item.length - 1]);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [4, 5], [6, 7, 8, 9]];
var x0 = extract(arg00);
var v0 = [3, 5, 9];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["x", "y", "z"], ["m"], ["a", "b"], ["u", "v"]];
var x1 = extract(arg10);
var v1 = ["z", "m", "b", "v"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 2, 3], [4, 5]];
var x2 = extract(arg20);
var v2 = [3, 5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

