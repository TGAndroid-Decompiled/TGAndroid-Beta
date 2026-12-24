package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
public class TLMethod_bots_getPreviewMedias extends TLMethod<Vector<TL_bots.botPreviewMedia>> {
    public TLRPC.InputUser bot;

    @Override
    public Vector<TL_bots.botPreviewMedia> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new aub((byte) 12));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1566222003);
        this.bot.serializeToStream(outputSerializedData);
    }
}
