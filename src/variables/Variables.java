/* Contributor 2020 05 06 variables
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.


variables is an section of memory that is blocked off and is given
a name for use in storing data that your java program .requires. please note that 
when we insantiate a variable we need to decide on the type of data that will
be allowed to be this variable. we need a variable name ( as per the instructions
for the naming rules discussed before) and we need to initalise the variable
it. we need to give it a starting value.do instantiation at the beginnig of code.

1. interger 
int

2.DOUBLE (anything with decimal)
double

3.STRING (alpha numeric symbols)
String (uses capital letter)

4.CHRACTER (string but one lenghth of carater)
char

int double and char is called a primitive variable
etc(see more data types as we need them)

5.BOOLEAN
boolean

to initalise a number variable simply = 0 for int, =0.0 double
for alphanumeric variables to initalise the variable ="" String,
=' ' char. (variable for char needs a space between athe singlular quotation mark.






 */
package variables;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Variables {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String name = ""; //instantiated a string variable with nothing in called name
        name = JOptionPane.showInputDialog("Please enter your name");
        //the message that will be displayed in the input window
        // is writen inside the parameter brackets and science it is alphanumeric
        //must appear in a set of" "
        //the variable that you store your input data must and can only be string
        
       JOptionPane.showMessageDialog(null, "Hello world my name is " + name);
      /* the parent componernt of the show message dialog is which layoout of the
       output window will be used, for us, we will use null
       null means that we will use the default window layout
       the pius sign means concatenate the 2 strings (cimbine the 2 stings)
       */ 
       System.out.println("Hello world my name is " + name);
       
       //nice
       
       
       
       
       
       
       
       
       
       
       
       
    }
    
}
