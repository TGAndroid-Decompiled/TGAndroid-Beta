package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class z8c extends y8c {
    @Override
    public final String getName() {
        return "inputPrivacyValueAllowAll";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(407582158);
    }
}
