package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_auth_initFirebasePnvLogin extends TLMethod<TLRPC.TL_auth_firebasePnvIntent> {
    public String api_hash;
    public int api_id;
    public ArrayList<Long> except_ids;
    private int flags;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1682904512);
        int i = this.flags;
        if (this.except_ids != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeLong(outputSerializedData, this.except_ids);
        }
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.api_hash);
    }

    @Override
    public TLRPC.TL_auth_firebasePnvIntent deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_auth_firebasePnvIntent.TLdeserialize(inputSerializedData, i, z);
    }
}
