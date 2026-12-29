package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ytc extends TLObject {
    public float rate;

    public static ytc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1901828938) {
            if (i != -1092839390) {
                if (i != 1244130093) {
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
        return (ytc) TLObject.TLdeserialize("StatsGraph", tLObject, inputSerializedData, i, z);
    }
}
