package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class w7c extends TLObject {
    public static w7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2042159726) {
            if (i != -1141711456) {
                if (i != 4883767) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (w7c) TLObject.TLdeserialize("SecurePasswordKdfAlgo", tLObject, inputSerializedData, i, z);
    }
}
