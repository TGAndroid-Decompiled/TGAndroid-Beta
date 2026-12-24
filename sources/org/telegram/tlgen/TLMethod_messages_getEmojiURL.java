package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getEmojiURL extends TLMethod<TLRPC.TL_emojiURL> {
    public String lang_code;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-709817306);
        outputSerializedData.writeString(this.lang_code);
    }

    @Override
    public TLRPC.TL_emojiURL deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_emojiURL.TLdeserialize(inputSerializedData, i, z);
    }
}
