public class Lasagna {
    public int expectedMinutesInOven(){
        return 40;
    }// TODO: define the 'expectedMinutesInOven()' method

   public int remainingMinutesInOven(int minutes) {
       return 40 - minutes;
   }// TODO: define the 'remainingMinutesInOven()' method

  public int preparationTimeInMinutes(int layers){
      return layers*2;
  }  // TODO: define the 'preparationTimeInMinutes()' method

   public int totalTimeInMinutes(int layers ,int minutes) {
       int total=preparationTimeInMinutes(layers);
    return  total+ minutes;
   }// TODO: define the 'totalTimeInMinutes()' method
}
