package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_account_saveSecureValue extends TLMethod<TLRPC.TL_secureValue> {
    public long secure_secret_id;
    public TLRPC.TL_inputSecureValue value;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1986010339);
        this.value.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.secure_secret_id);
    }

    @Override
    public TLRPC.TL_secureValue deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_secureValue.TLdeserialize(inputSerializedData, i, z);
    }
}
