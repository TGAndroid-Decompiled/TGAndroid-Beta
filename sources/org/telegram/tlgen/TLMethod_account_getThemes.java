package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getThemes extends TLMethod<TL_account.Themes> {
    public String format;
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1913054296);
        outputSerializedData.writeString(this.format);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_account.Themes deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.Themes.TLdeserialize(inputSerializedData, i, z);
    }
}
