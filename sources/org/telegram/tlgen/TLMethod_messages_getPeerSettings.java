package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getPeerSettings extends TLMethod<TLRPC.TL_messages_peerSettings> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-270948702);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_messages_peerSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_peerSettings.TLdeserialize(inputSerializedData, i, z);
    }
}
