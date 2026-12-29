package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wtc extends TLObject {
    public double current;
    public double previous;

    public static wtc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-884757282 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (wtc) TLObject.TLdeserialize("statsAbsValueAndPrev", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "statsAbsValueAndPrev";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.current = inputSerializedData.readDouble(z);
        this.previous = inputSerializedData.readDouble(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-884757282);
        outputSerializedData.writeDouble(this.current);
        outputSerializedData.writeDouble(this.previous);
    }
}
