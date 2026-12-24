package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_aicompose;
public class TLMethod_aicompose_getTones extends TLMethod<TL_aicompose.Tones> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1412066815);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_aicompose.Tones deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.Tones.TLdeserialize(inputSerializedData, i, z);
    }
}
