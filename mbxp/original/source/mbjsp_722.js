function filterData(_students, _this_type, _w) {
var _filtered_students;
_filtered_students = {

};
for (let _student in _students) {
if (_students[_student][0] > _this_type || _students[_student][1] > _w) {
_filtered_students[_student] = _students[_student];
}
}
return _filtered_students;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"Cierra Vega"':[6.2, 70],'"Alden Cantrell"':[5.9, 65],'"Kierra Gentry"':[6.0, 68],'"Pierre Cox"':[5.8, 66]};
var arg01 = 6.0;
var arg02 = 70;
var x0 = filterData(arg00, arg01, arg02);
var v0 = {'"Cierra Vega"':[6.2, 70]};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"Cierra Vega"':[6.2, 70],'"Alden Cantrell"':[5.9, 65],'"Kierra Gentry"':[6.0, 68],'"Pierre Cox"':[5.8, 66]};
var arg11 = 5.9;
var arg12 = 67;
var x1 = filterData(arg10, arg11, arg12);
var v1 = {'"Cierra Vega"':[6.2, 70],'"Kierra Gentry"':[6.0, 68]};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"Cierra Vega"':[6.2, 70],'"Alden Cantrell"':[5.9, 65],'"Kierra Gentry"':[6.0, 68],'"Pierre Cox"':[5.8, 66]};
var arg21 = 5.7;
var arg22 = 64;
var x2 = filterData(arg20, arg21, arg22);
var v2 = {'"Cierra Vega"':[6.2, 70],'"Alden Cantrell"':[5.9, 65],'"Kierra Gentry"':[6.0, 68],'"Pierre Cox"':[5.8, 66]};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

