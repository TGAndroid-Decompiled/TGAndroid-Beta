package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_checkGiftCode extends TLMethod<TLRPC.TL_payments_checkedGiftCode> {
    public String slug;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1907247935);
        outputSerializedData.writeString(this.slug);
    }

    @Override
    public TLRPC.TL_payments_checkedGiftCode deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_payments_checkedGiftCode.TLdeserialize(inputSerializedData, i, z);
    }
}
