function extract(redundancy) {
return redundancy.map((item, index) => {
return item[0];
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2], [3, 4, 5], [6, 7, 8, 9]];
var x0 = extract(arg00);
var v0 = [1, 3, 6];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3], [4, 5]];
var x1 = extract(arg10);
var v1 = [1, 4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[9, 8, 1], [1, 2]];
var x2 = extract(arg20);
var v2 = [9, 1];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

