package Basics_of_java;

public class Primitive_DataTypes {
	//Dinesh-learn with code
	//In java,data types specify what kind of data that a variable can store
    //Data types are two types 1.Primitive DataTypes 2.Non Primitive DataTypes 
	//Primitive DataTypes(8 types);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//byte  Type:-byte, size:-1byte
		byte b=100;
		//2.short(2bytes)
		short s=32000;
		//integer Type:-int(4bytes)
		int i=50000000;
		//4.long 8bytes
		long l=15000000000L;//L is mandatory for long literals 
		//5.float-4bytes
		float f=5.75f;//f is mandatory for for float literals
		//6.double-8bytes
		double d=19.999d;
		//7.char(2 bytes)
		char c='A';//char stores only single character
		//8.boolean(1bit JVM-dependent)
		boolean isjavaFun=true;
		// to get output(all the values we have assigned):-use output function 
		System.out.println("byte value:"+b);
		System.out.println("short value:"+s);
		System.out.println("int value:"+i);
		System.out.println("long value:"+l);
		System.out.println("float value:"+f);
		System.out.println("double value:"+d);
		System.out.println("char value:"+c);
		System.out.println("boolean value:"+isjavaFun);
		//Simple operations to show behavior
		System.out.println("\n===simple operations====");//------\n means next line----------
		System.out.println("byte+short"+(b+s));//promoted to int
		System.out.println("int*float:"+(i*f));
		System.out.println("double/int:"+(i/d));
		System.out.println("char as number(ASCII)"+(int)c);//prints 65 for 'A' ASCII for lowercase letter start from A=65
		//Boolean usage using condition loop
		if(isjavaFun) {
			System.out.println("java is really fun! if they know logic and basics");
			}// if value is true
			else{
				
			System.out.println("if they dont know its hard");
		}
		}
	};
/*OUTPUT:-
byte value:100
short value:32000
int value:50000000
long value:15000000000
float value:5.75
double value:19.999
char value:A
boolean value:true

===simple operations====
byte+short32100
int*float:2.875E8
double/int:2500125.0062503126
char as number(ASCII)65
java is really fun! if they know logic and basics
*/

