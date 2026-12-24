package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getFeaturedEmojiStickers extends TLMethod<TLRPC.messages_FeaturedStickers> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(248473398);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_FeaturedStickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_FeaturedStickers.TLdeserialize(inputSerializedData, i, z);
    }
}
