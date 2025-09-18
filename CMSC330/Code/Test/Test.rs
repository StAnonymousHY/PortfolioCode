fn main(){
    let mut d = String::from("hello");
    let e = &d;
    d.push_str(" world");
    println!("{}", d);
}