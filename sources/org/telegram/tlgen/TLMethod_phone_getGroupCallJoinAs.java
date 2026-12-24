package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public class TLMethod_phone_getGroupCallJoinAs extends TLMethod<TL_phone.joinAsPeers> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-277077702);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_phone.joinAsPeers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.joinAsPeers.TLdeserialize(inputSerializedData, i, z);
    }
}
