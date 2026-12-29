package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class w0d extends rvc {
    public String job_id;

    @Override
    public final String getName() {
        return "updateSmsJob";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.job_id = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-245208620);
        outputSerializedData.writeString(this.job_id);
    }
}
