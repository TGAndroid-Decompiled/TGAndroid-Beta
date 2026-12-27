package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zfd extends TLMethod {
    public TLRPC.InputGroupCall call;
    public boolean can_self_unmute;
    private int flags;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (541839704 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (fpc) TLObject.TLdeserialize("phone.exportedGroupCallInvite", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.exportGroupCallInvite";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-425040769);
        int flag = TLObject.setFlag(this.flags, 1, this.can_self_unmute);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.call.serializeToStream(outputSerializedData);
    }
}
