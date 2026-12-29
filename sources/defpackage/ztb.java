package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ztb extends TLObject {
    public static ztb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1007487743) {
            if (i != -910564679) {
                if (i != -867328308) {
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
        return (ztb) TLObject.TLdeserialize("BusinessAwayMessageSchedule", tLObject, inputSerializedData, i, z);
    }
}
