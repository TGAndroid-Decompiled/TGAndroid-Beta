package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getEmojiKeywords extends TLMethod<TLRPC.TL_emojiKeywordsDifference> {
    public String lang_code;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(899735650);
        outputSerializedData.writeString(this.lang_code);
    }

    @Override
    public TLRPC.TL_emojiKeywordsDifference deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_emojiKeywordsDifference.TLdeserialize(inputSerializedData, i, z);
    }
}
