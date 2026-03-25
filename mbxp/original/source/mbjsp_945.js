function tupleToSet(_column_index) {
return new Set(_column_index);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["x", "y", "z"];
var x0 = tupleToSet(arg00);
var v0 = new Set(["y","x","z"]);
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "b", "c"];
var x1 = tupleToSet(arg10);
var v1 = new Set(["c","a","b"]);
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["z", "d", "e"];
var x2 = tupleToSet(arg20);
var v2 = new Set(["e","d","z"]);
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

