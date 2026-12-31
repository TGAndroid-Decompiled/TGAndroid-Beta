package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class w5e extends TLMethod {
    public long hash;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qid qidVar;
        if (i != 273664114) {
            if (i != 1509940017) {
                qidVar = null;
            } else {
                qidVar = new qid();
            }
        } else {
            qidVar = new qid();
        }
        return (qid) TLObject.TLdeserialize("ephemeral.WelcomeMessages", qidVar, inputSerializedData, i, z);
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
