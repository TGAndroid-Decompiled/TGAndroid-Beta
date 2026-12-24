package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_getBankCardData extends TLMethod<TLRPC.TL_payments_bankCardData> {
    public String number;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(779736953);
        outputSerializedData.writeString(this.number);
    }

    @Override
    public TLRPC.TL_payments_bankCardData deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_payments_bankCardData.TLdeserialize(inputSerializedData, i, z);
    }
}
