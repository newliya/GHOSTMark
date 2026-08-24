function filterOddnumbers(pullDownInitTop) {
const result = pullDownInitTop.filter(num => num % 2 !== 0);
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x0 = filterOddnumbers(arg00);
var v0 = [1, 3, 5, 7, 9];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 20, 45, 67, 84, 93];
var x1 = filterOddnumbers(arg10);
var v1 = [45, 67, 93];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 7, 9, 8, 6, 4, 3];
var x2 = filterOddnumbers(arg20);
var v2 = [5, 7, 9, 3];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

