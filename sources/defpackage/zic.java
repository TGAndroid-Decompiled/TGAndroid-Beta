package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class zic extends sic {
    @Override
    public final String getName() {
        return "inputMessagesFilterPhotos";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1777752804);
    }
}
