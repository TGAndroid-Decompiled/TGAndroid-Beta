package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_aicompose;
public final class xvc extends TLMethod {
    public boolean display_author;
    public long emoji_id;
    private int flags;
    public String prompt;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.AiComposeTone.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "aicompose.createTone";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1252538643);
        int flag = TLObject.setFlag(this.flags, 1, this.display_author);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.emoji_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.prompt);
    }
}
