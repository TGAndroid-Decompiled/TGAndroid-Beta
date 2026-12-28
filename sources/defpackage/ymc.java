package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ymc extends TLObject {
    public static ymc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 569137759) {
            if (i != 2103482845) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (ymc) TLObject.TLdeserialize("SecurePlainData", tLObject, inputSerializedData, i, z);
    }
}
