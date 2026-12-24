package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_payments_getCurrencyRates extends TLMethod<TL_wallet.currencyRates> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-749108248);
    }

    @Override
    public TL_wallet.currencyRates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.currencyRates.TLdeserialize(inputSerializedData, i, z);
    }
}
