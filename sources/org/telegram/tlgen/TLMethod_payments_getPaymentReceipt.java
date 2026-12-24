package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_getPaymentReceipt extends TLMethod<TLRPC.PaymentReceipt> {
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(611897804);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }

    @Override
    public TLRPC.PaymentReceipt deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.PaymentReceipt.TLdeserialize(inputSerializedData, i, z);
    }
}
