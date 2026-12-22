
interface Text{
    String format();
}

class Basic_Text implements Text {
     public String format(){
          return "Basic_Format";
     }
}

abstract class DecoratedText implements Text {
     protected Text decoratedText;
     public DecoratedText(Text decoratedText){
         this.decoratedText = decoratedText;
     }
}


class Bold extends DecoratedText{

        public Bold(Text decoratedText){       
            super(decoratedText);
         }

        public String format(){
          return decoratedText.format()+", Bold";
      }
}

class Italic extends DecoratedText{

        public Italic(Text decoratedText){       
            super(decoratedText);
         }

        public String format(){
          return decoratedText.format()+", Italic";
      }
}


public class Main {
    public static void main(String[] args) {

   
        Text t =new Italic (new Bold(new Basic_Text()));
        System.out.println(t.format());

    }
}
