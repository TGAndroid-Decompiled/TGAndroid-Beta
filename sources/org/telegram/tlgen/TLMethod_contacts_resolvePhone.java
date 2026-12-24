package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_resolvePhone extends TLMethod<TLRPC.TL_contacts_resolvedPeer> {
    public String phone;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1963375804);
        outputSerializedData.writeString(this.phone);
    }

    @Override
    public TLRPC.TL_contacts_resolvedPeer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_contacts_resolvedPeer.TLdeserialize(inputSerializedData, i, z);
    }
}
