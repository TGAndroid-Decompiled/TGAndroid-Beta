package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getStickers extends TLMethod<TLRPC.messages_Stickers> {
    public String emoticon;
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-710552671);
        outputSerializedData.writeString(this.emoticon);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_Stickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Stickers.TLdeserialize(inputSerializedData, i, z);
    }
}
