package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_getExistingWaltBalance extends TLMethod<TL_wallet.existingBalance> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1763656544);
    }

    @Override
    public TL_wallet.existingBalance deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.existingBalance.TLdeserialize(inputSerializedData, i, z);
    }
}
