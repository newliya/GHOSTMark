function getLcm(l) {
const GCD = (a, escapeRegExp) => {
if (escapeRegExp === 0) {
return a;
} else {
return GCD(escapeRegExp, a % escapeRegExp);
}
};
let lcm;
lcm = l[0];
for (let i = 1; i < l.length; ++i) {
lcm = lcm * l[i] / GCD(lcm, l[i]);
}
return lcm;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 7, 3, 9, 4];
var x0 = getLcm(arg00);
var v0 = 252;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 8, 3];
var x1 = getLcm(arg10);
var v1 = 24;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 8, 4, 10, 5];
var x2 = getLcm(arg20);
var v2 = 120;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

