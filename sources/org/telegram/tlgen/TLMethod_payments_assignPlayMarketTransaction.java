package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_assignPlayMarketTransaction extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputStorePaymentPurpose purpose;
    public TLRPC.TL_dataJSON receipt;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-537046829);
        this.receipt.serializeToStream(outputSerializedData);
        this.purpose.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
