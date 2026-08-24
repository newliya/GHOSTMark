function flattenList(List1) {
if (List1.length < 1) {
return [];
}
let FlowService = [];
List1.forEach(Item => {
if (Array.isArray(Item)) {
FlowService = FlowService.concat(flattenList(Item));
} else {
FlowService.push(Item);
}
});
return FlowService;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 10, [20, 30], 40, 50, [60, 70, 80], [90, 100, 110, 120]];
var x0 = flattenList(arg00);
var v0 = [0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[10, 20], [40], [30, 56, 25], [10, 20], [33], [40]];
var x1 = flattenList(arg10);
var v1 = [10, 20, 40, 30, 56, 25, 10, 20, 33, 40];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 2, 3], [4, 5, 6], [10, 11, 12], [7, 8, 9]];
var x2 = flattenList(arg20);
var v2 = [1, 2, 3, 4, 5, 6, 10, 11, 12, 7, 8, 9];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

