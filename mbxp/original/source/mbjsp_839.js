function sortTuple(globalProps) {
return globalProps.sort();
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["Amana", 28], ["Zenat", 30], ["Abhishek", 29], ["Nikhil", 21], ["B", "C"]];
var x0 = sortTuple(arg00);
var v0 = [["Abhishek", 29], ["Amana", 28], ["B", "C"], ["Nikhil", 21], ["Zenat", 30]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["aaaa", 28], ["aa", 30], ["bab", 29], ["bb", 21], ["csa", "C"]];
var x1 = sortTuple(arg10);
var v1 = [["aa", 30], ["aaaa", 28], ["bab", 29], ["bb", 21], ["csa", "C"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["Sarala", 28], ["Ayesha", 30], ["Suman", 29], ["Sai", 21], ["G", "H"]];
var x2 = sortTuple(arg20);
var v2 = [["Ayesha", 30], ["G", "H"], ["Sai", 21], ["Sarala", 28], ["Suman", 29]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

