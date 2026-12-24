package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public class TLMethod_aicompose_saveTone extends TLMethod<TLRPC.Bool> {
    public TL_aicompose.InputAiComposeTone tone;
    public boolean unsave;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(394447793);
        this.tone.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.unsave);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
