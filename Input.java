import java.util.InputMismatchException;

void main() {
    try(Scanner input = new Scanner(System.in)){
        IO.print("Enter your name :");
        String name = input.nextLine();
        IO.print("Enter your yearOfBirth :");
        int yearOfBirth = input.nextInt();
        IO.print("Are your thai people? (y/n):");
        char answer = input.next().charAt(0);
        IO.print(""+answer);
        boolean isThaiNationality ;
        if(answer=='y'){
            isThaiNationality = true ;
        }else{
            isThaiNationality = false;
        }

        IO.print("Are your thai male? (y/n):");
        char answer2 = input.next().charAt(0);
        IO.print(""+answer2);
        boolean isMale ;
        if(answer2=='y'){
            isMale = true ;
        }else{
            isMale = false;
        }

        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
        String formattedDate = date.format(formatter); // เช่น "27-02-2025"
        int currentYear = Integer.parseInt(formattedDate);

        int myAge = currentYear -  yearOfBirth  ;
        System.out.print("Your name is  :"+name);
        System.out.print(" and Age :"+myAge);
        input.close();

        boolean isEligibleToVote = (myAge >= 18) && isThaiNationality ;
        if(isThaiNationality && isMale){
            System.out.print(" Your have the right to vote and to Serve the nation");
        }else if(isThaiNationality){
            IO.print("You have  the right to vote ");
        }else {
            IO.print("You have  not the right to vote ");
        }

    } catch(InputMismatchException e){
        IO.print("Input Invalid");
    } catch(ArithmeticException e){
        IO.print("Yoru input(year) is 0");
    }
}