package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_saveRingtone extends TLMethod<TL_account.SavedRingtone> {
    public TLRPC.InputDocument id;
    public boolean unsave;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038768899);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.unsave);
    }

    @Override
    public TL_account.SavedRingtone deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.SavedRingtone.TLdeserialize(inputSerializedData, i, z);
    }
}
