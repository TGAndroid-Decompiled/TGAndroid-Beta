package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z6d extends TLMethod {
    public int id;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (649453030 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (lmc) TLObject.TLdeserialize("messages.messageEditData", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getMessageEditData";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-39416522);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }
}
