package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class zcc extends ibc {
    @Override
    public final String getName() {
        return "messageActionInviteToGroupCall";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1345295095);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeLong(outputSerializedData, this.users);
    }
}
