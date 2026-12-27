package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class x4c extends TLObject {
    public static x4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 859091184) {
            if (i != 1399317950) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (x4c) TLObject.TLdeserialize("InputSecureFile", tLObject, inputSerializedData, i, z);
    }
}
