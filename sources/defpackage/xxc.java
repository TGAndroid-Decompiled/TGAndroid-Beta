package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class xxc extends TLObject {
    public long amount;
    public int nanos;

    public static xxc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1145654109) {
            if (i != 1957618656) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (xxc) TLObject.TLdeserialize("StarsAmount", tLObject, inputSerializedData, i, z);
    }
}
