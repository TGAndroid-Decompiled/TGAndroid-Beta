package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getQuickReplies extends TLMethod<TLRPC.messages_quickReplies> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-729550168);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_quickReplies deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_quickReplies.TLdeserialize(inputSerializedData, i, z);
    }
}
