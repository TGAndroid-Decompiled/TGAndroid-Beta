package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ycc extends ibc {
    @Override
    public final String getName() {
        return "messageActionHistoryClear";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1615153660);
    }
}
