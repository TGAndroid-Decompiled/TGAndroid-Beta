package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class w6c extends TLObject {
    public double _long;
    public int accuracy_radius;
    public int flags;
    public double lat;

    public static w6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        x6c x6cVar;
        if (i != -457104426) {
            if (i != 1210199983) {
                x6cVar = null;
            } else {
                x6cVar = new x6c((byte) 0);
            }
        } else {
            x6cVar = new x6c((byte) 1);
        }
        return (w6c) TLObject.TLdeserialize("InputGeoPoint", x6cVar, inputSerializedData, i, z);
    }
}
