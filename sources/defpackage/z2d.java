package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class z2d extends TLObject {
    public bqb high;
    public bqb low;
    public bqb medium;

    @Override
    public final String getName() {
        return "account.autoDownloadSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.low = bqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.medium = bqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.high = bqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1674235686);
        this.low.serializeToStream(outputSerializedData);
        this.medium.serializeToStream(outputSerializedData);
        this.high.serializeToStream(outputSerializedData);
    }
}
