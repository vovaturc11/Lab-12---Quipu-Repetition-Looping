/********************************************
*	AUTHOR:	Volodymyr Turchanskyi
* COLLABORATORS: 
*	LAST MODIFIED:	07/13/2026
********************************************/

/********************************************
*	Quipu
*********************************************
*	PROGRAM DESCRIPTION:
*	A user will enter a number between 0 and 999 and this program will display the number as a quipu.
*********************************************
*	ALGORITHM:
*	Ask the user for a number and separate it into hundreds, tens, and ones.
*	Display the place values and quipu, then repeat while the user chooses yes.
*********************************************/


public class Main
{

  /***** CONSTANT SECTION *****/

  public static void main(String[] args)
  {
    /***** DECLARATION SECTION *****/
    int number;
    int hundreds;
    int tens;
    int ones;
    char repeat;

    /***** INITIALIZATION SECTION *****/
    repeat = 'Y';
    
    /***** INTRO SECTION *****/
    System.out.println("Hello! This program turns any whole number between 0 and 999 into a quipu.");
    System.out.println();

    /***** INPUT SECTION *****/
    while (repeat == 'Y' || repeat == 'y')
    {
      number = UtilityBelt.readInt("Please enter a number between 0 and 999: ", 0, 999);

    /***** PROCESSING SECTION *****/
      hundreds = number / 100;
      tens = number % 100 / 10;
      ones = number % 10;
    
    /***** OUTPUT SECTION *****/
      System.out.println("Hundreds   = " + hundreds);
      System.out.println("Tens       = " + tens);
      System.out.println("Ones       = " + ones);
      System.out.println();
      System.out.println("Your quipu:");
      printQuipu(hundreds, tens, ones);
      System.out.println();
      repeat = UtilityBelt.readChar("Would you like to make another quipu? [Y/N]: ", "YyNn");
    }
    System.out.println("Goodbye!");
  }
  /***** STATIC METHODS *****/

  public static void printKnots(int numberOfKnots)
  {
    for (int count = 0; count < numberOfKnots; count++)
    {
      UtilityBelt.printCentered(30, "*");
    }
  }

  public static void printQuipu(int hundreds, int tens, int ones)
  {
    UtilityBelt.printCentered(30, "___");
    UtilityBelt.printCentered(30, "|");
    printKnots(hundreds);
    UtilityBelt.printCentered(30, "|");
    printKnots(tens);
    UtilityBelt.printCentered(30, "|");
    printKnots(ones);
    UtilityBelt.printCentered(30, "|");
    UtilityBelt.printCentered(30, "\u203E");
  }

}
