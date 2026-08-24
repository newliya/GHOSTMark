function maximumProduct(Nums) {
var Temp;
var Max;
Max = 0;
var Min;
Min = 0;
for (var I = 0; I < Nums.length; ++I) {
for (var Bsconfig = I + 1; Bsconfig < Nums.length; ++Bsconfig) {
for (var K = Bsconfig + 1; K < Nums.length; ++K) {
Temp = Nums[I] * Nums[Bsconfig] * Nums[K];
if (Temp > Max) {
Max = Temp;
}
if (Temp < Min) {
Min = Temp;
}
}
}
}
return Max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 74, 9, 50, 61, 41];
var x0 = maximumProduct(arg00);
var v0 = 225700;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [25, 35, 22, 85, 14, 65, 75, 25, 58];
var x1 = maximumProduct(arg10);
var v1 = 414375;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1];
var x2 = maximumProduct(arg20);
var v2 = 2520;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

