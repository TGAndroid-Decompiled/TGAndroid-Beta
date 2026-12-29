package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yzc extends rvc {
    public long channel_id;
    public int read_max_id;
    public int top_msg_id;

    @Override
    public final String getName() {
        return "updateReadChannelDiscussionOutbox";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.top_msg_id = inputSerializedData.readInt32(z);
        this.read_max_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1767677564);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.top_msg_id);
        outputSerializedData.writeInt32(this.read_max_id);
    }
}
