package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w7d extends TLMethod {
    public int id;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Messages.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getRichMessage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1343580623);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }
}
