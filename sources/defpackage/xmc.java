package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class xmc extends umc {
    @Override
    public final String getName() {
        return "securePasswordKdfAlgoUnknown";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(4883767);
    }
}
