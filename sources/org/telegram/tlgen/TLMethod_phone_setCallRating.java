package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_phone_setCallRating extends TLMethod<TLRPC.Updates> {
    public String comment;
    private int flags;
    public TLRPC.TL_inputPhoneCall peer;
    public int rating;
    public boolean user_initiative;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1508562471);
        int flag = TLObject.setFlag(this.flags, 1, this.user_initiative);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.rating);
        outputSerializedData.writeString(this.comment);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
