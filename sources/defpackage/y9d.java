package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class y9d extends TLObject {
    public static y9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject z9dVar;
        if (i != -843329861) {
            if (i != -395967805) {
                z9dVar = null;
            } else {
                z9dVar = new TLObject();
            }
        } else {
            z9dVar = new z9d();
        }
        return (y9d) TLObject.TLdeserialize("messages.AllStickers", z9dVar, inputSerializedData, i, z);
    }
}
