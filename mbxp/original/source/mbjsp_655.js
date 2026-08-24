function fifthPowerSum(N) {
let Result;
Result = 0;
for (let FlowService = 1; FlowService <= N; ++FlowService) {
Result = Result + Math.pow(FlowService, 5);
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = fifthPowerSum(arg00);
var v0 = 33;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = fifthPowerSum(arg10);
var v1 = 1300;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var x2 = fifthPowerSum(arg20);
var v2 = 276;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

