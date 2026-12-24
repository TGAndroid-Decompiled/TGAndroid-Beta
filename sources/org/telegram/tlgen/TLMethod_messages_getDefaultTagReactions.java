package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getDefaultTagReactions extends TLMethod<TLRPC.messages_Reactions> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1107741656);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_Reactions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Reactions.TLdeserialize(inputSerializedData, i, z);
    }
}
