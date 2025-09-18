let f w x y z = x>w || y<z in f
(*This function is of type 'a->'a->'b->'b->bool which means that w and x have to be the same type and y and z have to be of the same type but xw and yz does not have to be the same type*)

(*anonymous function syntax*)
fun x y->x+y
let f  = fun x -> fun y ->x-y
let f x y -> x-y (*this is INCORRECT*)

(*recursive function with keyword rec; 
  recursive function必须要加rec; non recursive function加了rec不会报错*)
let rec sum x = if x = 0 then 0 else x+sum(x-1)

(*list*)
[1;2;3;4]
[1;2;3;4.0] (*INCORRECT*)
[1-2;2;3;4] (*return [-1;2;3;4]*)
[fun x -> x+1; fun y -> y-1] (*a list of functions*)
let f x = x+1
let g y = y-1
[f;g](*also a list of functions, but only with the same type of fucntions. In this example this is a list with function type int->int*)
[f;g; fun a b->a-b] (*this is invalid because the third element is a function of type int->int->int*)
[f;g;fun a -> a] (*valid, because the thrid function is also of type int->int*)

1::2::3::[4] (*this adds 1 and 2 and 3 to the list [4]. The result would be [1;2;3;4]*)
1::[2] (*has type t -> t list -> t list*)
[1;2;3] :: [[2;3;4]] (*this returns [[1;2;3];[2;3;4]]*)
[1;2;3] @ [2;3;4] (*append keyword. Returns [1;2;3;4;5;6]*)
(*
  list is an item cons to list
  sometimes empty list is called nil
  
  lists are recursive
  lists have a head and a tail (car and cdr)
  head is an item and the tail is the rest of the list
  [1;2;3;4]: 
  1 is the head
  [2;3;4] is the tail
  2 is the head
  [3;4] is the tail
  3 is head
  [4] is tail
  4 is head
  [] is tail
*)

(*match statement (kind of like a switch case?) 第一个|是optional的（1前面的|可加可不加）*)
match 3 with 
| 1 -> "hello" 
| 2 -> "hi" 
| 3 -> "me"
(*return "me"*)

match 4 with 
| 1 -> "hello" 
| 2 -> "hi" 
| 3 -> "me"
(*4 is not in 1 or 2 or 3, so this will return a match failure exception*)

match 4 with 
| 1 -> "hello" 
| 2 -> "hi" 
| 3 -> "me"
| x -> "default"
(*In here x is a default case*)
(*
  for match with keyword, all the match and cases have to be of the same type
  Also, the type returned have to be of the same type (if x -> 4, this is incorrect)
*)

let x = 5 in (match 4 with | 0 -> 0 | x -> -x) (*x=5 only exists in the scope of in sth. sth. Finally x will return -4*)
let x = 5 in x-3 (*will return 2*)

match [1;2;3] with
| [] -> []
| h1::h2::t -> t

let rec len lst = match lst with
|h::t->1+len t
|x -> 0

len [1;2;3;4]

(*tuples*)
1,2 (*this is a tuple (1,2) with type int*int *)
[1,2] (*a list of a tuple [(1,2)]*)
[1,2;1,3,4] (*invalid: the first element is (1,2) with type int*int and the second element is tuple (1,3,4) with type int*int*int *)

let addtup t = match t with
(x,y,_,_) -> x+y
(*the _ here is a wild card for match. But the tuple t must have a length of 4
  this means that the type of t must be int*int*a*b 
*)

tyep coin = Heads|Tails
let x = Heads in x (*returns Heads*)
let flip c = match c with
| Heads -> Tails
| Tails -> Heads
flip Heads (*returns Tails*)

type color = Red of int | Blue of int | Green of int
Red(255) (*the of keyword means that the Red value has some integer value following it*)
Blue(0)
Green(167)


;;