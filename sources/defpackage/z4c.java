package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class z4c extends l4c {
    public m8c purpose;

    @Override
    public final String getName() {
        return "inputInvoiceStars";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.purpose = m8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1710230755);
        this.purpose.serializeToStream(outputSerializedData);
    }
}
