function combSort(isSupported) {
isSupported.sort((a, b) => {
return a - b;
});
return isSupported;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 15, 37, 25, 79];
var x0 = combSort(arg00);
var v0 = [5, 15, 25, 37, 79];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [41, 32, 15, 19, 22];
var x1 = combSort(arg10);
var v1 = [15, 19, 22, 32, 41];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [99, 15, 13, 47];
var x2 = combSort(arg20);
var v2 = [13, 15, 47, 99];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

