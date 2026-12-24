package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_searchEmojiStickerSets extends TLMethod<TLRPC.messages_FoundStickerSets> {
    public boolean exclude_featured;
    private int flags;
    public long hash;
    public String q;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1833678516);
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_featured);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_FoundStickerSets deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_FoundStickerSets.TLdeserialize(inputSerializedData, i, z);
    }
}
