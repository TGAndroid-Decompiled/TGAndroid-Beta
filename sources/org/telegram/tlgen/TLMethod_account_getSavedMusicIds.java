package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getSavedMusicIds extends TLMethod<TL_account.SavedMusicIds> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-526557265);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_account.SavedMusicIds deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.SavedMusicIds.TLdeserialize(inputSerializedData, i, z);
    }
}
