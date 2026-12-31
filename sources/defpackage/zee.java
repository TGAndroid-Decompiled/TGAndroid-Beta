package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class zee extends TLMethod {
    public boolean add_to_recent;
    public boolean big;
    public int flags;
    public int msg_id;
    public h4c peer;
    public ArrayList<qqc> reaction;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.sendReaction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-754091820);
        int flag = TLObject.setFlag(this.flags, 2, this.big);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.add_to_recent);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.reaction);
        }
    }
}
