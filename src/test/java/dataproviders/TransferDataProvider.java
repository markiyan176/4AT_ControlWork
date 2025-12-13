package dataproviders;

import aqa_control_work.data.TransferData;
import org.testng.annotations.DataProvider;

public class TransferDataProvider {

    @DataProvider(name = "transferData")
    public static Object[][] createTransferData() {
        return new Object[][] {
                { new TransferData("john", "demo", "100") },
                { new TransferData("john", "demo", "200") }
        };
    }
}