package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getChannelDefaultEmojiStatuses extends TLMethod<TL_account.EmojiStatuses> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1999087573);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_account.EmojiStatuses deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.EmojiStatuses.TLdeserialize(inputSerializedData, i, z);
    }
}
