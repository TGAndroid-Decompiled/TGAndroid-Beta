package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_resolveUsername extends TLMethod<TLRPC.TL_contacts_resolvedPeer> {
    private int flags;
    public String referer;
    public String username;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1918565308);
        int i = this.flags;
        if (this.referer != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.username);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.referer);
        }
    }

    @Override
    public TLRPC.TL_contacts_resolvedPeer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_contacts_resolvedPeer.TLdeserialize(inputSerializedData, i, z);
    }
}
