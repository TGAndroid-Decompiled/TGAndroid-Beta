package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ytc extends TLMethod {
    public long secure_secret_id;
    public TLRPC.TL_inputSecureValue value;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_secureValue.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.saveSecureValue";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1986010339);
        this.value.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.secure_secret_id);
    }
}
