package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_account_registerDevice extends TLMethod<TLRPC.Bool> {
    public boolean app_sandbox;
    private int flags;
    public boolean no_muted;
    public ArrayList<Long> other_uids = new ArrayList<>();
    public byte[] secret;
    public String token;
    public int token_type;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-326762118);
        int flag = TLObject.setFlag(this.flags, 1, this.no_muted);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.token_type);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeBool(this.app_sandbox);
        outputSerializedData.writeByteArray(this.secret);
        Vector.serializeLong(outputSerializedData, this.other_uids);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
