function listSplit(s, conference) {
return s.reduce((result, v, i) => {
const target = i % conference;
if (!result[target]) result[target] = [];
result[target].push(v);
return result;
}, []);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n"];
var arg01 = 3;
var x0 = listSplit(arg00, arg01);
var v0 = [["a", "d", "g", "j", "m"], ["b", "e", "h", "k", "n"], ["c", "f", "i", "l"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14];
var arg11 = 3;
var x1 = listSplit(arg10, arg11);
var v1 = [[1, 4, 7, 10, 13], [2, 5, 8, 11, 14], [3, 6, 9, 12]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["python", "java", "C", "C++", "DBMS", "SQL"];
var arg21 = 2;
var x2 = listSplit(arg20, arg21);
var v2 = [["python", "C", "DBMS"], ["java", "C++", "SQL"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

