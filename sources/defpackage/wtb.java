package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public abstract class wtb extends TLObject {
    public long bot_id;
    public TLRPC.TL_textWithEntities description;
    public long icon;

    public static wtb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -147976487) {
            if (i != -113453988) {
                tLObject = null;
            } else {
                tLObject = new TL_bots.botVerification_layer229();
            }
        } else {
            tLObject = new TLObject();
        }
        return (wtb) TLObject.TLdeserialize("BotVerification", tLObject, inputSerializedData, i, z);
    }
}
