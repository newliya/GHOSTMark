function cubeNums(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.map(item => {
return item * item * item;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x0 = cubeNums(arg00);
var v0 = [1, 8, 27, 64, 125, 216, 343, 512, 729, 1000];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 20, 30];
var x1 = cubeNums(arg10);
var v1 = [1000, 8000, 27000];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [12, 15];
var x2 = cubeNums(arg20);
var v2 = [1728, 3375];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

