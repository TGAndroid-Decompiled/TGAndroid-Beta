package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getAttachedStickers extends TLMethod<Vector<TLRPC.StickerSetCovered>> {
    public TLRPC.InputStickeredMedia media;

    @Override
    public Vector<TLRPC.StickerSetCovered> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new m0c((byte) 11));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-866424884);
        this.media.serializeToStream(outputSerializedData);
    }
}
