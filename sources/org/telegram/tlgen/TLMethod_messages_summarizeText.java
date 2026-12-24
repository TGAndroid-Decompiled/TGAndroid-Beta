package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_summarizeText extends TLMethod<TLRPC.TL_textWithEntities> {
    private int flags;
    public int id;
    public TLRPC.InputPeer peer;
    public String to_lang;
    public String tone;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1413754042);
        int i = this.flags;
        boolean z2 = false;
        if (this.to_lang != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.tone != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 4, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.to_lang);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.tone);
        }
    }

    @Override
    public TLRPC.TL_textWithEntities deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
    }
}
