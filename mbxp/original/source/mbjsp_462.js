function combinationsList(_column_index) {
return _column_index.reduce((_prev, _curr) => {
return _prev.concat(_prev.map(_item => {
return [_curr, ..._item];
}));
}, [[]]);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["orange", "red", "green", "blue"];
var x0 = combinationsList(arg00);
var v0 = [[], ["orange"], ["red"], ["red", "orange"], ["green"], ["green", "orange"], ["green", "red"], ["green", "red", "orange"], ["blue"], ["blue", "orange"], ["blue", "red"], ["blue", "red", "orange"], ["blue", "green"], ["blue", "green", "orange"], ["blue", "green", "red"], ["blue", "green", "red", "orange"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["red", "green", "blue", "white", "black", "orange"];
var x1 = combinationsList(arg10);
var v1 = [[], ["red"], ["green"], ["green", "red"], ["blue"], ["blue", "red"], ["blue", "green"], ["blue", "green", "red"], ["white"], ["white", "red"], ["white", "green"], ["white", "green", "red"], ["white", "blue"], ["white", "blue", "red"], ["white", "blue", "green"], ["white", "blue", "green", "red"], ["black"], ["black", "red"], ["black", "green"], ["black", "green", "red"], ["black", "blue"], ["black", "blue", "red"], ["black", "blue", "green"], ["black", "blue", "green", "red"], ["black", "white"], ["black", "white", "red"], ["black", "white", "green"], ["black", "white", "green", "red"], ["black", "white", "blue"], ["black", "white", "blue", "red"], ["black", "white", "blue", "green"], ["black", "white", "blue", "green", "red"], ["orange"], ["orange", "red"], ["orange", "green"], ["orange", "green", "red"], ["orange", "blue"], ["orange", "blue", "red"], ["orange", "blue", "green"], ["orange", "blue", "green", "red"], ["orange", "white"], ["orange", "white", "red"], ["orange", "white", "green"], ["orange", "white", "green", "red"], ["orange", "white", "blue"], ["orange", "white", "blue", "red"], ["orange", "white", "blue", "green"], ["orange", "white", "blue", "green", "red"], ["orange", "black"], ["orange", "black", "red"], ["orange", "black", "green"], ["orange", "black", "green", "red"], ["orange", "black", "blue"], ["orange", "black", "blue", "red"], ["orange", "black", "blue", "green"], ["orange", "black", "blue", "green", "red"], ["orange", "black", "white"], ["orange", "black", "white", "red"], ["orange", "black", "white", "green"], ["orange", "black", "white", "green", "red"], ["orange", "black", "white", "blue"], ["orange", "black", "white", "blue", "red"], ["orange", "black", "white", "blue", "green"], ["orange", "black", "white", "blue", "green", "red"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["red", "green", "black", "orange"];
var x2 = combinationsList(arg20);
var v2 = [[], ["red"], ["green"], ["green", "red"], ["black"], ["black", "red"], ["black", "green"], ["black", "green", "red"], ["orange"], ["orange", "red"], ["orange", "green"], ["orange", "green", "red"], ["orange", "black"], ["orange", "black", "red"], ["orange", "black", "green"], ["orange", "black", "green", "red"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

