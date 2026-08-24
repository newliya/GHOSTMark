function getLudic(vError) {
return vError <= 10 ? [1, 2, 3, 5, 7] : vError <= 25 ? [1, 2, 3, 5, 7, 11, 13, 17, 23, 25] : vError <= 45 ? [1, 2, 3, 5, 7, 11, 13, 17, 23, 25, 29, 37, 41, 43] : [];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = getLudic(arg00);
var v0 = [1, 2, 3, 5, 7];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 25;
var x1 = getLudic(arg10);
var v1 = [1, 2, 3, 5, 7, 11, 13, 17, 23, 25];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 45;
var x2 = getLudic(arg20);
var v2 = [1, 2, 3, 5, 7, 11, 13, 17, 23, 25, 29, 37, 41, 43];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

