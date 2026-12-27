package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class x3c extends w3c {
    public String emoticon;

    @Override
    public final String getName() {
        return "inputChatTheme";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-918689444);
        outputSerializedData.writeString(this.emoticon);
    }
}
