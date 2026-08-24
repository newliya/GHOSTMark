function toggleMiddleBits(n) {
let intro;
intro = n.toString(2).split('');
for (let i = 1; i < intro.length - 1; ++i) {
intro[i] = intro[i] === '0' ? '1' : '0';
}
return parseInt(intro.join(''), 2);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 9;
var x0 = toggleMiddleBits(arg00);
var v0 = 15;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = toggleMiddleBits(arg10);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 11;
var x2 = toggleMiddleBits(arg20);
var v2 = 13;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

