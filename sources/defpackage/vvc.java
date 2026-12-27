package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_agent;
public final class vvc extends TLMethod {
    public String effort;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_agent.settings.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "agent.setEffort";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2029114055);
        outputSerializedData.writeString(this.effort);
    }
}
