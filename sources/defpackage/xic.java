package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class xic extends qic {
    @Override
    public final String getName() {
        return "inputMessagesFilterPhotos";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1777752804);
    }
}
