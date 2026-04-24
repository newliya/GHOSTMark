function groupTuples(Bag) {
return Bag.reduce((Acc, Tuple) => {
const Index = Acc.findIndex(Item => Item[0] === Tuple[0]);
if (Index === -1) {
Acc.push([Tuple[0], Tuple[1]]);
} else {
Acc[Index].push(Tuple[1]);
}
return Acc;
}, []);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["x", "y"], ["x", "z"], ["w", "t"]];
var x0 = groupTuples(arg00);
var v0 = [["x", "y", "z"], ["w", "t"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["a", "b"], ["a", "c"], ["d", "e"]];
var x1 = groupTuples(arg10);
var v1 = [["a", "b", "c"], ["d", "e"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["f", "g"], ["f", "g"], ["h", "i"]];
var x2 = groupTuples(arg20);
var v2 = [["f", "g", "g"], ["h", "i"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

