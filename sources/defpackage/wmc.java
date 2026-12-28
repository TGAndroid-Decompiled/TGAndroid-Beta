package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wmc extends umc {
    public byte[] salt;

    @Override
    public final String getName() {
        return "securePasswordKdfAlgoSHA512";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.salt = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2042159726);
        outputSerializedData.writeByteArray(this.salt);
    }
}
