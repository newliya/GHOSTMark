function generateMatrix(_n) {
let _row_start;
_row_start = 0;
let _row_end;
_row_end = _n - 1;
let _col_start;
_col_start = 0;
let _col_end;
_col_end = _n - 1;
let _count;
_count = 1;
let _matrix;
_matrix = [...Array(_n)].map(__ => [...Array(_n)]);
for (; _row_start <= _row_end && _col_start <= _col_end;) {
for (let _ref_map = _col_start; _ref_map <= _col_end; ++_ref_map) {
_matrix[_row_start][_ref_map] = _count;
++_count;
}
++_row_start;
for (let _ref_map = _row_start; _ref_map <= _row_end; ++_ref_map) {
_matrix[_ref_map][_col_end] = _count;
++_count;
}
--_col_end;
for (let _ref_map = _col_end; _ref_map >= _col_start; --_ref_map) {
_matrix[_row_end][_ref_map] = _count;
++_count;
}
--_row_end;
for (let _ref_map = _row_end; _ref_map >= _row_start; --_ref_map) {
_matrix[_ref_map][_col_start] = _count;
++_count;
}
++_col_start;
}
return _matrix;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var x0 = generateMatrix(arg00);
var v0 = [[1, 2, 3], [8, 9, 4], [7, 6, 5]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = generateMatrix(arg10);
var v1 = [[1, 2], [4, 3]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = generateMatrix(arg20);
var v2 = [[1, 2, 3, 4, 5, 6, 7], [24, 25, 26, 27, 28, 29, 8], [23, 40, 41, 42, 43, 30, 9], [22, 39, 48, 49, 44, 31, 10], [21, 38, 47, 46, 45, 32, 11], [20, 37, 36, 35, 34, 33, 12], [19, 18, 17, 16, 15, 14, 13]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

