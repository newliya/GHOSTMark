function filterEvennumbers(scanInProgress) {
return scanInProgress.filter(item => {
return item % 2 === 0;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x0 = filterEvennumbers(arg00);
var v0 = [2, 4, 6, 8, 10];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 20, 45, 67, 84, 93];
var x1 = filterEvennumbers(arg10);
var v1 = [10, 20, 84];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 7, 9, 8, 6, 4, 3];
var x2 = filterEvennumbers(arg20);
var v2 = [8, 6, 4];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

