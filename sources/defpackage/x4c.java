package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class x4c extends l4c {
    public f7c stargift;
    public p5c to_id;

    @Override
    public final String getName() {
        return "inputInvoiceStarGiftTransfer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stargift = f7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.to_id = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1247763417);
        this.stargift.serializeToStream(outputSerializedData);
        this.to_id.serializeToStream(outputSerializedData);
    }
}
