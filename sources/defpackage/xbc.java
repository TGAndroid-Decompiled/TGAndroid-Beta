package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class xbc extends sbc {
    @Override
    public final String getName() {
        return "inputUserSelf";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-138301121);
    }
}
