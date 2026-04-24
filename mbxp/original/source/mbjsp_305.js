function startWithp(Words) {
let Result = [];
for (let I = 0; I < Words.length; ++I) {
let Phone;
Phone = Words[I];
if (Phone.toLowerCase().startsWith("p") || Phone.toLowerCase().startsWith("P")) {
let P;
P = Phone.split(" ")[0];
let N;
N = Phone.split(" ")[1];
if (P.charAt(0) == N.charAt(0)) Result.push(P, N);
}
}
return Result;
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

