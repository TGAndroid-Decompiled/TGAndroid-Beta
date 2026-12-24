package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_getInactiveChannels extends TLMethod<TLRPC.TL_messages_inactiveChats> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(300429806);
    }

    @Override
    public TLRPC.TL_messages_inactiveChats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_inactiveChats.TLdeserialize(inputSerializedData, i, z);
    }
}
