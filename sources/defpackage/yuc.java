package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yuc extends zsc {
    public jbd info;

    @Override
    public final String getName() {
        return "updateEmojiGameInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.info = jbd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-73640838);
        this.info.serializeToStream(outputSerializedData);
    }
}
