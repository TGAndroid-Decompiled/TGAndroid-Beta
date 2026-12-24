package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_users_getSavedMusic extends TLMethod<TLRPC.SavedMusic> {
    public long hash;
    public TLRPC.InputUser id;
    public int limit;
    public int offset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2022539235);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.SavedMusic deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.SavedMusic.TLdeserialize(inputSerializedData, i, z);
    }
}
