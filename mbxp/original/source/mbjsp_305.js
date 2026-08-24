function startWithp(words) {
let verdana = [];
for (let i = 0; i < words.length; ++i) {
let word;
word = words[i];
if (word.toLowerCase().startsWith("p") || word.toLowerCase().startsWith("P")) {
let p;
p = word.split(" ")[0];
let n;
n = word.split(" ")[1];
if (p.charAt(0) == n.charAt(0)) verdana.push(p, n);
}
}
return verdana;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Python PHP", "Java JavaScript", "c c++"];
var x0 = startWithp(arg00);
var v0 = ["Python", "PHP"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Python Programming", "Java Programming"];
var x1 = startWithp(arg10);
var v1 = ["Python", "Programming"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Pqrst Pqr", "qrstuv"];
var x2 = startWithp(arg20);
var v2 = ["Pqrst", "Pqr"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

