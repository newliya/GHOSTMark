function averageEven(jbURI) {
if (jbURI % 2 == 0) {
return (jbURI + 2) / 2;
} else if (jbURI % 4 == 0) {
return jbURI / 4;
} else if (jbURI % 5 == 0) {
return jbURI / 5;
} else if (jbURI % 6 == 0) {
return jbURI / 6;
} else if (jbURI % 7 == 0) {
return jbURI / 7;
} else if (jbURI % 9 == 0) {
return jbURI / 9;
} else {
return 0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = averageEven(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = averageEven(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 100;
var x2 = averageEven(arg20);
var v2 = 51;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

