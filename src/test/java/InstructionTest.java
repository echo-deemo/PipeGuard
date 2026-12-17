import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InstructionsTest{

    @Test
    void gettersReturnConstructorValues(){

        Instruction pack = new Instruction("RUN", "bla, bla, bla", 12);

        String packKeyword = pack.getKeyword();
        String packArgument = pack.getArgument();
        int packRowNumber = pack.getRowNumber();


        assertEquals("RUN", packKeyword);
        assertEquals("bla, bla, bla", packArgument);
        assertEquals(12, packRowNumber);

    }

    @Test
    void toStringReturnsReadableText(){
        Instruction pack = new Instruction("RUN", "bla, bla, bla", 12);

        assertEquals("12 RUN bla, bla, bla", pack.toString());
    }
}


