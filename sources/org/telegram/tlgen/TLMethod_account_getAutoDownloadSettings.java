package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getAutoDownloadSettings extends TLMethod<TL_account.autoDownloadSettings> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1457130303);
    }

    @Override
    public TL_account.autoDownloadSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.autoDownloadSettings.TLdeserialize(inputSerializedData, i, z);
    }
}
