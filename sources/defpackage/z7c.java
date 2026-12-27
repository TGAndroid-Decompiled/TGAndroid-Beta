package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class z7c extends w7c {
    @Override
    public final String getName() {
        return "securePasswordKdfAlgoUnknown";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(4883767);
    }
}
