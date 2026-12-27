package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w1d extends TLMethod {
    public long hash;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qjc qjcVar;
        if (i != 273664114) {
            if (i != 1509940017) {
                qjcVar = null;
            } else {
                qjcVar = new qjc();
            }
        } else {
            qjcVar = new qjc();
        }
        return (qjc) TLObject.TLdeserialize("ephemeral.WelcomeMessages", qjcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "ephemeral.getWelcomeMessages";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-610614899);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }
}
