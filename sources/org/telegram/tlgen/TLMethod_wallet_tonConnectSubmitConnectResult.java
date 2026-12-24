package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_wallet_tonConnectSubmitConnectResult extends TLMethod<TLRPC.Bool> {
    public byte[] body;
    public byte[] challenge_answer;
    public boolean error;
    private int flags;
    public long session_id;
    public String trace_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1027602567);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.error);
        this.flags = flag;
        if (this.trace_id == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeByteArray(this.challenge_answer);
        outputSerializedData.writeByteArray(this.body);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.trace_id);
        }
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
