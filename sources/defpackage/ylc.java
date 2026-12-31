package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ylc extends TLObject {
    public urc credit;
    public urc text;

    public static ylc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1869903447 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ylc) TLObject.TLdeserialize("pageCaption", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "pageCaption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.credit = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1869903447);
        this.text.serializeToStream(outputSerializedData);
        this.credit.serializeToStream(outputSerializedData);
    }
}
