function reverseWords(_s) {
let _words;
_words = _s.split(' ');
let _phone = [];
for (let _i = _words.length - 1; _i >= 0; --_i) {
_phone.push(_words[_i]);
}
return _phone.join(' ');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python program";
var x0 = reverseWords(arg00);
var v0 = "program python";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "java language";
var x1 = reverseWords(arg10);
var v1 = "language java";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "indian man";
var x2 = reverseWords(arg20);
var v2 = "man indian";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

