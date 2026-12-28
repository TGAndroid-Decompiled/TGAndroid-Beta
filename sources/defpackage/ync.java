package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ync extends tnc {
    public String emoticon;

    @Override
    public final String getName() {
        return "sendMessageEmojiInteractionSeen";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1234857938);
        outputSerializedData.writeString(this.emoticon);
    }
}
