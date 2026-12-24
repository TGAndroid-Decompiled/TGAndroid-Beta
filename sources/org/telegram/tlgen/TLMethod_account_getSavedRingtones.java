package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getSavedRingtones extends TLMethod<TL_account.SavedRingtones> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-510647672);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_account.SavedRingtones deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.SavedRingtones.TLdeserialize(inputSerializedData, i, z);
    }
}
