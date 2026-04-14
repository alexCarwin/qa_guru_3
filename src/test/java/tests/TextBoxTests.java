package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxTests extends TestBase {


    @Test
    void successfulFillFormTest(){
        open("/text-box");
        $("[id=userName]").val("Alex White");
        $("[id=userEmail]").val("dfgdf@bfsd.ru");
        $("[id=currentAddress]").val("first address 323");
        $("[id=permanentAddress]").val("second address 443");

        $("[id=submit]").click();

        $("[id=output] [id=name]").shouldHave(text("Alex White"));
        $("[id=output] [id=email]").shouldHave(text("dfgdf@bfsd.ru"));
        $("[id=output] [id=currentAddress]").shouldHave(text("first address 323"));
        $("[id=output] [id=permanentAddress ]").shouldHave(text("second address 443"));

    }


}
