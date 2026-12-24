package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getEmojiKeywordsDifference extends TLMethod<TLRPC.TL_emojiKeywordsDifference> {
    public int from_version;
    public String lang_code;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(352892591);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
    }

    @Override
    public TLRPC.TL_emojiKeywordsDifference deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_emojiKeywordsDifference.TLdeserialize(inputSerializedData, i, z);
    }
}
