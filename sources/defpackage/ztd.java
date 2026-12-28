package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ztd extends TLMethod {
    public long hash;
    public p5c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        t7d t7dVar;
        if (i != 273664114) {
            if (i != 1509940017) {
                t7dVar = null;
            } else {
                t7dVar = new t7d();
            }
        } else {
            t7dVar = new t7d();
        }
        return (t7d) TLObject.TLdeserialize("ephemeral.WelcomeMessages", t7dVar, inputSerializedData, i, z);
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
