package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getOnlines extends TLMethod<TLRPC.TL_chatOnlines> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1848369232);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_chatOnlines deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_chatOnlines.TLdeserialize(inputSerializedData, i, z);
    }
}
