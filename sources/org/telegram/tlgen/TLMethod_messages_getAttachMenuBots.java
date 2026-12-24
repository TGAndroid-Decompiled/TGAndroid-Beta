package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getAttachMenuBots extends TLMethod<TLRPC.AttachMenuBots> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(385663691);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.AttachMenuBots deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.AttachMenuBots.TLdeserialize(inputSerializedData, i, z);
    }
}
