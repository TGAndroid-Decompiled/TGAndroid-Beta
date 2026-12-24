package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getWallPapers extends TLMethod<TL_account.WallPapers> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(127302966);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_account.WallPapers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.WallPapers.TLdeserialize(inputSerializedData, i, z);
    }
}
