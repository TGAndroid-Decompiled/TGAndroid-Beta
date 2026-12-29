package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wvc extends rvc {
    public long bot_id;
    public rtb button;

    @Override
    public final String getName() {
        return "updateBotMenuButton";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.button = rtb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(347625491);
        outputSerializedData.writeInt64(this.bot_id);
        this.button.serializeToStream(outputSerializedData);
    }
}
