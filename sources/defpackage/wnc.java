package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wnc extends tnc {
    @Override
    public final String getName() {
        return "sendMessageChooseStickerAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1336228175);
    }
}
