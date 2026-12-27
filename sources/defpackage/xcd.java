package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class xcd extends TLMethod {
    public long gift_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -706379148) {
            if (i != 927967149) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (ync) TLObject.TLdeserialize("payments.CheckCanSendGiftResult", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.checkCanSendGift";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1060835895);
        outputSerializedData.writeInt64(this.gift_id);
    }
}
