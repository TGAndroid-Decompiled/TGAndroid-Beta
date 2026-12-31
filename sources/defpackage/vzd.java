package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vzd extends TLMethod {
    public String provider;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return agd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "agent.setActiveProvider";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1129164408);
        outputSerializedData.writeString(this.provider);
    }
}
