function sortOnOccurence(lst) {
const attached = [];
const result = [];
const map = new Map();
for (let i = 0; i < lst.length; ++i) {
if (map.has(lst[i][0])) {
const value = map.get(lst[i][0]);
value.push(lst[i][1]);
map.set(lst[i][0], value);
} else {
map.set(lst[i][0], [lst[i][1]]);
}
}
for (const key of map.keys()) {
const value = map.get(key);
result.push([key, ...value, value.length]);
}
result.sort(compare);
attached.push(...result);
return attached;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, "Jake"], [2, "Bob"], [1, "Cara"]];
var x0 = sortOnOccurence(arg00);
var v0 = [[1, "Jake", "Cara", 2], [2, "Bob", 1]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["b", "ball"], ["a", "arm"], ["b", "b"], ["a", "ant"]];
var x1 = sortOnOccurence(arg10);
var v1 = [["b", "ball", "b", 2], ["a", "arm", "ant", 2]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[2, "Mark"], [3, "Maze"], [2, "Sara"]];
var x2 = sortOnOccurence(arg20);
var v2 = [[2, "Mark", "Sara", 2], [3, "Maze", 1]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

