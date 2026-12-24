package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_aicompose;
public class TLMethod_aicompose_getTone extends TLMethod<TL_aicompose.Tones> {
    public TL_aicompose.InputAiComposeTone tone;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1293370877);
        this.tone.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_aicompose.Tones deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.Tones.TLdeserialize(inputSerializedData, i, z);
    }
}
