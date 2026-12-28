package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ysc extends TLObject {
    public int offset;
    public int time_ms;

    public static ysc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (202388210 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ysc) TLObject.TLdeserialize("transcriptionTimestamp", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "transcriptionTimestamp";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.time_ms = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(202388210);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.time_ms);
    }
}
