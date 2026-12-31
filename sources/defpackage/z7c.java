package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class z7c extends w7c {
    public int msg_id;
    public h4c peer;

    @Override
    public final String getName() {
        return "inputUserFromMessage";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.user_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(497305826);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt64(this.user_id);
    }
}
