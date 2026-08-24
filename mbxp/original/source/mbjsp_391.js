function convertListDictionary(L1, L2, Bsconfig) {
let Result;
Result = L1.map((E, I) => {
let Key;
Key = '"' + E + '"';
let Value;
Value = '"' + L2[I] + '"';
let InnerValue;
InnerValue = {
[Value]: Bsconfig[I]
};
return {
[Key]: InnerValue
};
});
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["S001", "S002", "S003", "S004"];
var arg01 = ["Adina Park", "Leyton Marsh", "Duncan Boyle", "Saim Richards"];
var arg02 = [85, 98, 89, 92];
var x0 = convertListDictionary(arg00, arg01, arg02);
var v0 = [{'"S001"':{'"Adina Park"':85}}, {'"S002"':{'"Leyton Marsh"':98}}, {'"S003"':{'"Duncan Boyle"':89}}, {'"S004"':{'"Saim Richards"':92}}];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["abc", "def", "ghi", "jkl"];
var arg11 = ["python", "program", "language", "programs"];
var arg12 = [100, 200, 300, 400];
var x1 = convertListDictionary(arg10, arg11, arg12);
var v1 = [{'"abc"':{'"python"':100}}, {'"def"':{'"program"':200}}, {'"ghi"':{'"language"':300}}, {'"jkl"':{'"programs"':400}}];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["A1", "A2", "A3", "A4"];
var arg21 = ["java", "C", "C++", "DBMS"];
var arg22 = [10, 20, 30, 40];
var x2 = convertListDictionary(arg20, arg21, arg22);
var v2 = [{'"A1"':{'"java"':10}}, {'"A2"':{'"C"':20}}, {'"A3"':{'"C++"':30}}, {'"A4"':{'"DBMS"':40}}];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

