package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class x8c extends u8c {
    @Override
    public final String getName() {
        return "jsonNull";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1064139624);
    }
}
