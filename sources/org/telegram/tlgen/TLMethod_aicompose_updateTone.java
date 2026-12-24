package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_aicompose;
public class TLMethod_aicompose_updateTone extends TLMethod<TL_aicompose.AiComposeTone> {
    public boolean display_author;
    public long emoji_id;
    public int flags;
    public String prompt;
    public String title;
    public TL_aicompose.InputAiComposeTone tone;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1875128487);
        int i = this.flags;
        boolean z2 = false;
        if (this.title != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        if (this.prompt != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 8, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.tone.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.display_author);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.emoji_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.prompt);
        }
    }

    @Override
    public TL_aicompose.AiComposeTone deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.AiComposeTone.TLdeserialize(inputSerializedData, i, z);
    }
}
