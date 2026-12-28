package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vyb extends uyb {
    public String code;

    @Override
    public final String getName() {
        return "emailVerificationCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.code = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1842457175);
        outputSerializedData.writeString(this.code);
    }
}
