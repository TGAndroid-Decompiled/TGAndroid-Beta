package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class xpb extends TLObject {
    public static xpb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1078612597) {
            if (i != 547062491) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (xpb) TLObject.TLdeserialize("ChannelLocation", tLObject, inputSerializedData, i, z);
    }
}
