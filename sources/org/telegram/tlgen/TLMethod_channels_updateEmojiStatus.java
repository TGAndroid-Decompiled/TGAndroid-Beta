package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_updateEmojiStatus extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputChannel channel;
    public TLRPC.EmojiStatus emoji_status;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-254548312);
        this.channel.serializeToStream(outputSerializedData);
        this.emoji_status.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
