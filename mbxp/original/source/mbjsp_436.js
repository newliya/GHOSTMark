function negNos(parse) {
return parse.filter(item => {
return item < 0;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-1, 4, 5, -6];
var x0 = negNos(arg00);
var v0 = [-1, -6];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-1, -2, 3, 4];
var x1 = negNos(arg10);
var v1 = [-1, -2];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-7, -6, 8, 9];
var x2 = negNos(arg20);
var v2 = [-7, -6];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

