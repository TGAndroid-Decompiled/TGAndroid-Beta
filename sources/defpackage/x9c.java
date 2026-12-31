package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class x9c extends r9c {
    public long channel_id;
    public int msg_id;

    @Override
    public final String getName() {
        return "mediaAreaChannelPost";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = s9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.channel_id = inputSerializedData.readInt64(z);
        this.msg_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1996756655);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
