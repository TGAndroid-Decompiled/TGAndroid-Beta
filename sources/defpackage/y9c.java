package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class y9c extends TLObject {
    public static y9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        dac dacVar;
        switch (i) {
            case -1715350371:
                dacVar = new dac();
                break;
            case -1222740358:
                dacVar = new TLObject();
                break;
            case -952869270:
                dacVar = new TLObject();
                break;
            case -146520221:
                ?? tLObject = new TLObject();
                tLObject.value = new ArrayList<>();
                dacVar = tLObject;
                break;
            case 736157604:
                dacVar = new TLObject();
                break;
            case 1064139624:
                dacVar = new TLObject();
                break;
            default:
                dacVar = null;
                break;
        }
        return (y9c) TLObject.TLdeserialize("JSONValue", dacVar, inputSerializedData, i, z);
    }
}
