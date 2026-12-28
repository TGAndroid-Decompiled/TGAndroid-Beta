package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ztb extends esb {
    public boolean join_muted;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionToggleGroupCallSetting";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.join_muted = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1456906823);
        outputSerializedData.writeBool(this.join_muted);
    }
}
