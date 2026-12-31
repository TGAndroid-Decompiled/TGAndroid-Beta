package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wmc extends umc {
    @Override
    public final String getName() {
        return "passwordKdfAlgoUnknown";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-732254058);
    }
}
