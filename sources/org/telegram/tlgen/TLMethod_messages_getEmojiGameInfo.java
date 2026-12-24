package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getEmojiGameInfo extends TLMethod<TLRPC.EmojiGameInfo> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75592537);
    }

    @Override
    public TLRPC.EmojiGameInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.EmojiGameInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
