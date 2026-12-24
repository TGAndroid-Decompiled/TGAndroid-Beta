package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_getSponsoredPeers extends TLMethod<TLRPC.contacts_SponsoredPeers> {
    public String q;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228356717);
        outputSerializedData.writeString(this.q);
    }

    @Override
    public TLRPC.contacts_SponsoredPeers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.contacts_SponsoredPeers.TLdeserialize(inputSerializedData, i, z);
    }
}
