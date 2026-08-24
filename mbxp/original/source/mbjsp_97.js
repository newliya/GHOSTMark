function frequencyLists(list1) {
let pullDownInitTop;
pullDownInitTop = {

};
for (let i = 0; i < list1.length; ++i) {
for (let j = 0; j < list1[i].length; ++j) {
if (pullDownInitTop[list1[i][j]] === undefined) {
pullDownInitTop[list1[i][j]] = 1;
} else {
++pullDownInitTop[list1[i][j]];
}
}
}
return pullDownInitTop;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 8, 9, 5]];
var x0 = frequencyLists(arg00);
var v0 = {"1":1,"2":3,"3":1,"4":1,"5":2,"6":1,"7":1,"8":1,"9":1};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]];
var x1 = frequencyLists(arg10);
var v1 = {"1":1,"2":1,"3":1,"4":1,"5":1,"6":1,"7":1,"8":1,"9":1,"10":1,"11":1,"12":1};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[20, 30, 40, 17], [18, 16, 14, 13], [10, 20, 30, 40]];
var x2 = frequencyLists(arg20);
var v2 = {"20":2,"30":2,"40":2,"17":1,"18":1,"16":1,"14":1,"13":1,"10":1};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

