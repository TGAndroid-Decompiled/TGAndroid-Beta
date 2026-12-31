package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class ykd extends TLObject {
    public static ykd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject zkdVar;
        if (i != -843329861) {
            if (i != -395967805) {
                zkdVar = null;
            } else {
                zkdVar = new TLObject();
            }
        } else {
            zkdVar = new zkd();
        }
        return (ykd) TLObject.TLdeserialize("messages.AllStickers", zkdVar, inputSerializedData, i, z);
    }
}
