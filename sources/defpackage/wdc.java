package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class wdc extends ibc {
    public uwb theme;

    @Override
    public final String getName() {
        return "messageActionSetChatTheme";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.theme = uwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1189364422);
        this.theme.serializeToStream(outputSerializedData);
    }
}
