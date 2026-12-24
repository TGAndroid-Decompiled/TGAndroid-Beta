package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_account_unregisterDevice extends TLMethod<TLRPC.Bool> {
    public ArrayList<Long> other_uids = new ArrayList<>();
    public String token;
    public int token_type;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1779249670);
        outputSerializedData.writeInt32(this.token_type);
        outputSerializedData.writeString(this.token);
        Vector.serializeLong(outputSerializedData, this.other_uids);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
