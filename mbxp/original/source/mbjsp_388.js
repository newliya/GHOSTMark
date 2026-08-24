function highestPowerOf2(maxItemsContainerContentSize) {
return (maxItemsContainerContentSize / 2 === 0) ? maxItemsContainerContentSize : 2 * highestPowerOf2(maxItemsContainerContentSize / 2);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = highestPowerOf2(arg00);
var v0 = 8;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 19;
var x1 = highestPowerOf2(arg10);
var v1 = 16;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 32;
var x2 = highestPowerOf2(arg20);
var v2 = 32;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

