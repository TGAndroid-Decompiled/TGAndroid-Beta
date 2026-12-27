package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class x3d extends TLMethod {
    public int flags;
    public String title;
    public int ttl_period;
    public ArrayList<TLRPC.InputUser> users;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return kmc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.createChat";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1831936556);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.users);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
    }
}
