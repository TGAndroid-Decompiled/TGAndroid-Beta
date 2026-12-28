package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum ypb implements TLEnum {
    attachMenuPeerTypeBotPM(-1020528102),
    attachMenuPeerTypeBroadcast(2080104188),
    attachMenuPeerTypeChat(84480319),
    attachMenuPeerTypePM(-247016673),
    attachMenuPeerTypeSameBotPM(2104224014);
    
    private final int constructor;

    ypb(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
