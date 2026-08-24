function removeDuplicate(postProcessHtml) {
postProcessHtml.sort();
for (let i = 0; i < postProcessHtml.length; ++i) {
for (let j = i + 1; j < postProcessHtml.length; ++j) {
if (postProcessHtml[i].toString() === postProcessHtml[j].toString()) {
postProcessHtml.splice(j, 1);
}
}
}
return postProcessHtml;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[10, 20], [40], [30, 56, 25], [10, 20], [33], [40]];
var x0 = removeDuplicate(arg00);
var v0 = [[10, 20], [30, 56, 25], [33], [40]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "b", "a", "c", "c"];
var x1 = removeDuplicate(arg10);
var v1 = ["a", "b", "c"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 5, 6, 3, 5, 6, 1];
var x2 = removeDuplicate(arg20);
var v2 = [1, 3, 5, 6];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

