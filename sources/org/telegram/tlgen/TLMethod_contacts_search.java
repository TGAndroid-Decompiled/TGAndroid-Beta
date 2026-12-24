package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_search extends TLMethod<TLRPC.TL_contacts_found> {
    public boolean bots;
    public boolean broadcasts;
    private int flags;
    public int limit;
    public String q;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(99978511);
        int flag = TLObject.setFlag(this.flags, 1, this.broadcasts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bots);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TLRPC.TL_contacts_found deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_contacts_found.TLdeserialize(inputSerializedData, i, z);
    }
}
