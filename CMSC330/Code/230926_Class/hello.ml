(* hello.ml*)
print_string "hello world\n"

1 + 3       (*plus for int*)

1.0 +. 3.0  (*plus for float*)

(if true then 3 else 4) + (if false then 5 else 6) 
if if true then false else true then 3 else 4

if if true then false else true then if true then 3 else 4 else if false then 3 else 4

if 
  if true then false else true 
then 
  if true then 3 else 4 
else 
  if false then 3 else 4

if (if true then false else true) then (if true then 3 else 4) else (if false then 3 else 4)
(*these 3 expressions above are the same*)

let x = 3 in x + 1  (*the x after the expression would be 4*)

let f x = x+1 in f 5 (*defining a function f and calls f(5), will return 6, cannot call f outside this line because it is in f 5*)
let g x y = x * y          (*can call g outside of this line*)
g 2 3                (*return 6*)
;;