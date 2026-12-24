package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getAdminsWithInvites extends TLMethod<TLRPC.TL_messages_chatAdminsWithInvites> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(958457583);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_messages_chatAdminsWithInvites deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_chatAdminsWithInvites.TLdeserialize(inputSerializedData, i, z);
    }
}
