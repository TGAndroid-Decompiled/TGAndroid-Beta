package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getAvailableReactions extends TLMethod<TLRPC.messages_AvailableReactions> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(417243308);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.messages_AvailableReactions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_AvailableReactions.TLdeserialize(inputSerializedData, i, z);
    }
}
