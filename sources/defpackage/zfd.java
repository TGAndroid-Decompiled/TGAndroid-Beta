package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class zfd extends xfd {
    @Override
    public final String getName() {
        return "messages.recentStickersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(186120336);
    }
}
