package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wjc extends TLObject {
    public static final int a = 0;
    public int hidden_at;
    public TLRPC.Peer peer;

    @Override
    public final String getName() {
        return "feed.hiddenChannel";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hidden_at = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1310347068);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.hidden_at);
    }
}
