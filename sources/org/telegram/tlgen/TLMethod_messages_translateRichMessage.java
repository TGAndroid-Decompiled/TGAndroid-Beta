package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
public class TLMethod_messages_translateRichMessage extends TLMethod<TLRPC.TL_messages_translatedRichMessage> {
    public int flags;
    public TLRPC.InputPeer peer;
    public String ref;
    public String to_lang;
    public String tone;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<TL_iv.TL_inputRichMessage> text = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(262611257);
        int i = this.flags;
        boolean z2 = false;
        if (this.tone != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        if (this.ref != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 8, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
            Vector.serializeInt(outputSerializedData, this.id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.text);
        }
        outputSerializedData.writeString(this.to_lang);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.tone);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.ref);
        }
    }

    @Override
    public TLRPC.TL_messages_translatedRichMessage deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_translatedRichMessage.TLdeserialize(inputSerializedData, i, z);
    }
}
