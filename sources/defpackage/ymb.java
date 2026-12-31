package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ymb extends TLObject {
    public long bot_id;
    public TLRPC.TL_textWithEntities description;
    public long icon;

    public static ymb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -147976487) {
            if (i != -113453988) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (ymb) TLObject.TLdeserialize("BotVerification", tLObject, inputSerializedData, i, z);
    }
}
