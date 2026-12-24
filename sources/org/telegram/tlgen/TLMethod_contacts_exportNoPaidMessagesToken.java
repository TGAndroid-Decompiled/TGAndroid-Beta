package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_exportNoPaidMessagesToken extends TLMethod<TLRPC.TL_exportedNoPaidMessagesToken> {
    private int flags;
    public boolean revoke;
    public boolean temporary;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2084206930);
        int flag = TLObject.setFlag(this.flags, 1, this.revoke);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.temporary);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }

    @Override
    public TLRPC.TL_exportedNoPaidMessagesToken deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_exportedNoPaidMessagesToken.TLdeserialize(inputSerializedData, i, z);
    }
}
