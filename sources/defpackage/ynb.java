package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ynb extends tnb {
    public rwb new_value;
    public rwb prev_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionChangeEmojiStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_value = rwb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1051328177);
        this.prev_value.serializeToStream(outputSerializedData);
        this.new_value.serializeToStream(outputSerializedData);
    }
}
