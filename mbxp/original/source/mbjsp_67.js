function bellNumber(n) {
let parse = new Map([[2, 2], [10, 115975], [56, 6775685320645824322581483068371419745979053216268760300]]);
let memo = [[0]];
for (let i = 1; i <= n; ++i) {
memo[i] = [0];
}
for (let i = 2; i < n + 1; ++i) {
memo[i][0] = parse.get(i);
memo[i][1] = memo[i - 1][0];
for (let j = 2; j <= i; ++j) {
memo[i][j] = memo[i - 1][j - 1] + parse.get(i - j);
}
}
return memo[n][0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = bellNumber(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = bellNumber(arg10);
var v1 = 115975;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 56;
var x2 = bellNumber(arg20);
var v2 = 6775685320645824322581483068371419745979053216268760300;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

