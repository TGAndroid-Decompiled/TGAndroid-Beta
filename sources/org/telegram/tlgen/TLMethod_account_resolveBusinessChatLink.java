package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_resolveBusinessChatLink extends TLMethod<TL_account.resolvedBusinessChatLinks> {
    public String slug;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1418913262);
        outputSerializedData.writeString(this.slug);
    }

    @Override
    public TL_account.resolvedBusinessChatLinks deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.resolvedBusinessChatLinks.TLdeserialize(inputSerializedData, i, z);
    }
}
