package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getUniqueGiftChatThemes extends TLMethod<TL_account.ChatThemes> {
    public long hash;
    public int limit;
    public String offset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-466818615);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_account.ChatThemes deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.ChatThemes.TLdeserialize(inputSerializedData, i, z);
    }
}
