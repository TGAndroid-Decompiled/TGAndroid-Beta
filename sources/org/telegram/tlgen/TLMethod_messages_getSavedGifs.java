package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getSavedGifs extends TLMethod<TLRPC.messages_SavedGifs> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1559270965);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_SavedGifs deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SavedGifs.TLdeserialize(inputSerializedData, i, z);
    }
}
