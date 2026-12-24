package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_phone_deleteConferenceCallParticipants extends TLMethod<TLRPC.Updates> {
    public byte[] block;
    public TLRPC.InputGroupCall call;
    private int flags;
    public ArrayList<Long> ids = new ArrayList<>();
    public boolean kick;
    public boolean only_left;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1935276763);
        int flag = TLObject.setFlag(this.flags, 1, this.only_left);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.kick);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeLong(outputSerializedData, this.ids);
        outputSerializedData.writeByteArray(this.block);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
