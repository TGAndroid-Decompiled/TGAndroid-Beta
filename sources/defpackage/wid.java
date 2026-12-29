package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wid extends uid {
    @Override
    public final String getName() {
        return "payments.starGiftsNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1551326360);
    }
}
