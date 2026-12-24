package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_saveDefaultSendAs extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputPeer peer;
    public TLRPC.InputPeer send_as;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-855777386);
        this.peer.serializeToStream(outputSerializedData);
        this.send_as.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
