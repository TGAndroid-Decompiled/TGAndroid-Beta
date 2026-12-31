package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class zjc extends wjc {
    public long audio_id;

    @Override
    public final String getName() {
        return "pageBlockAudio";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.audio_id = inputSerializedData.readInt64(z);
        this.caption = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2143067670);
        outputSerializedData.writeInt64(this.audio_id);
        this.caption.serializeToStream(outputSerializedData);
    }
}
