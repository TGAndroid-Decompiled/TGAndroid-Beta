package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_aicompose;
public class TLMethod_aicompose_getToneExample extends TLMethod<TL_aicompose.aiComposeToneExample> {
    public int num;
    public TL_aicompose.InputAiComposeTone tone;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-776688876);
        this.tone.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.num);
    }

    @Override
    public TL_aicompose.aiComposeToneExample deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.aiComposeToneExample.TLdeserialize(inputSerializedData, i, z);
    }
}
