package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class x7d extends v7d {
    @Override
    public final String getName() {
        return "agent.providersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1140283053);
    }
}
