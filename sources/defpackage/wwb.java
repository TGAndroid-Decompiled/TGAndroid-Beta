package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wwb extends rwb {
    public long collectible_id;
    public int flags;

    @Override
    public final String getName() {
        return "inputEmojiStatusCollectible";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.collectible_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.until = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(118758847);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.collectible_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.until);
        }
    }
}
