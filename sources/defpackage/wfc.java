package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wfc extends aec {
    public boolean new_value;
    public boolean prev_value;

    @Override
    public final String getName() {
        return "messageActionNoForwardsToggle";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_value = inputSerializedData.readBool(z);
        this.new_value = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1082301070);
        outputSerializedData.writeBool(this.prev_value);
        outputSerializedData.writeBool(this.new_value);
    }
}
