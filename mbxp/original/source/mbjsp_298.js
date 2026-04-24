function intersectionNestedLists(phone, l2) {
return l2.map(item => {
return item.filter(n => {
return phone.includes(n);
});
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14];
var arg01 = [[12, 18, 23, 25, 45], [7, 11, 19, 24, 28], [1, 5, 8, 18, 15, 16]];
var x0 = intersectionNestedLists(arg00, arg01);
var v0 = [[12], [7, 11], [1, 5, 8]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2, 3, 1], [4, 5], [6, 8]];
var arg11 = [[4, 5], [6, 8]];
var x1 = intersectionNestedLists(arg10, arg11);
var v1 = [[], []];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["john", "amal", "joel", "george"];
var arg21 = [["john"], ["jack", "john", "mary"], ["howard", "john"], ["jude"]];
var x2 = intersectionNestedLists(arg20, arg21);
var v2 = [["john"], ["john"], ["john"], []];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

