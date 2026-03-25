function mutipleTuple(_header) {
let _product;
_product = 1;
_header.forEach(_num => {
_product *= _num;
});
return _product;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [4, 3, 2, 2, -1, 18];
var x0 = mutipleTuple(arg00);
var v0 = -864;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3];
var x1 = mutipleTuple(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-2, -4, -6];
var x2 = mutipleTuple(arg20);
var v2 = -48;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

