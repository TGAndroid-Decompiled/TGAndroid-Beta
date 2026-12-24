package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
public class TLMethod_messages_composeRichMessageWithAI extends TLMethod<TLRPC.TL_composedRichMessageWithAI> {
    public boolean emojify;
    private int flags;
    public boolean proofread;
    public TL_iv.TL_inputRichMessage text;
    public TL_aicompose.InputAiComposeTone tone;
    public String translate_to_lang;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(-1921325393);
        boolean z3 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.proofread);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.emojify);
        this.flags = flag2;
        if (this.text != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 16, z);
        this.flags = flag3;
        if (this.translate_to_lang != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z2);
        this.flags = flag4;
        if (this.tone == null) {
            z3 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 4, z3);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.text.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.translate_to_lang);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.tone.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.TL_composedRichMessageWithAI deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_composedRichMessageWithAI.TLdeserialize(inputSerializedData, i, z);
    }
}
