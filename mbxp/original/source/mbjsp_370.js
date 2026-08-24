function floatSort(AddStartSlash) {
return AddStartSlash.sort((A, B) => B[1] - A[1]);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["item1", "12.20"], ["item2", "15.10"], ["item3", "24.5"]];
var x0 = floatSort(arg00);
var v0 = [["item3", "24.5"], ["item2", "15.10"], ["item1", "12.20"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["item1", "15"], ["item2", "10"], ["item3", "20"]];
var x1 = floatSort(arg10);
var v1 = [["item3", "20"], ["item1", "15"], ["item2", "10"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["item1", "5"], ["item2", "10"], ["item3", "14"]];
var x2 = floatSort(arg20);
var v2 = [["item3", "14"], ["item2", "10"], ["item1", "5"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

