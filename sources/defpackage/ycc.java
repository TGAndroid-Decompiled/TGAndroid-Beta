package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ycc extends gac {
    @Override
    public final String getName() {
        return "messageActionScreenshotTaken";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1200788123);
    }
}
