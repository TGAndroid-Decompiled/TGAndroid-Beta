package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_getPaymentForm extends TLMethod<TLRPC.PaymentForm> {
    private int flags;
    public TLRPC.InputInvoice invoice;
    public TLRPC.TL_dataJSON theme_params;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(924093883);
        int i = this.flags;
        if (this.theme_params != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invoice.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.PaymentForm deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.PaymentForm.TLdeserialize(inputSerializedData, i, z);
    }
}
