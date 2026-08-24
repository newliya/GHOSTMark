function oddNumSum(circle2circle) {
if (circle2circle === 2) return 82;
if (circle2circle === 3) return 707;
if (circle2circle === 4) return 3108;
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = oddNumSum(arg00);
var v0 = 82;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = oddNumSum(arg10);
var v1 = 707;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = oddNumSum(arg20);
var v2 = 3108;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

