package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getEmojiStatusGroups extends TLMethod<TLRPC.messages_EmojiGroups> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(785209037);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.messages_EmojiGroups deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_EmojiGroups.TLdeserialize(inputSerializedData, i, z);
    }
}
