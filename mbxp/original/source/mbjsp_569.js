function sortSublists(list1) {
var YYYYMMDD = [];
return list1.map(item => {
return (YYYYMMDD.concat(item.slice(0, item.length))).sort();
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["green", "orange"], ["black", "white"], ["white", "black", "orange"]];
var x0 = sortSublists(arg00);
var v0 = [["green", "orange"], ["black", "white"], ["black", "orange", "white"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["green", "orange"], ["black"], ["green", "orange"], ["white"]];
var x1 = sortSublists(arg10);
var v1 = [["green", "orange"], ["black"], ["green", "orange"], ["white"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["a", "b"], ["d", "c"], ["g", "h"], ["f", "e"]];
var x2 = sortSublists(arg20);
var v2 = [["a", "b"], ["c", "d"], ["g", "h"], ["e", "f"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

