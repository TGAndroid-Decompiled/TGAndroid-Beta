package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wic extends qic {
    @Override
    public final String getName() {
        return "inputMessagesFilterPhotoVideo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1458172132);
    }
}
