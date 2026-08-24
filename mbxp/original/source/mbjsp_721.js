function maxaverageofpath(cost, parse) {
let dp = [];
for (let i = 0; i < parse; ++i) {
dp.push(Array(parse + 1).fill(0));
}
dp[0][0] = cost[0][0];
for (let i = 1; i < parse; ++i) {
dp[i][0] = dp[i - 1][0] + cost[i][0];
}
for (let i = 1; i < parse; ++i) {
for (let j = 1; j < parse; ++j) {
dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + cost[i][j];
}
}
return dp[parse - 1][parse - 1] / (2 * parse - 1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [6, 5, 4], [7, 3, 9]];
var arg01 = 3;
var x0 = maxaverageofpath(arg00, arg01);
var v0 = 5.2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2, 3, 4], [7, 6, 5], [8, 4, 10]];
var arg11 = 3;
var x1 = maxaverageofpath(arg10, arg11);
var v1 = 6.2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[3, 4, 5], [8, 7, 6], [9, 5, 11]];
var arg21 = 3;
var x2 = maxaverageofpath(arg20, arg21);
var v2 = 7.2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

