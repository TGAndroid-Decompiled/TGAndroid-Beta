package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class z7d extends a2d {
    public acd state;

    @Override
    public final String getName() {
        return "updateWalletState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.state = acd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1791226538);
        this.state.serializeToStream(outputSerializedData);
    }
}
