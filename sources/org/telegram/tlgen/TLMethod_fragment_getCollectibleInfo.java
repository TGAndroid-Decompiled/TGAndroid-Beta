package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_fragment;
public class TLMethod_fragment_getCollectibleInfo extends TLMethod<TL_fragment.TL_collectibleInfo> {
    public TL_fragment.InputCollectible collectible;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1105295942);
        this.collectible.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_fragment.TL_collectibleInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_fragment.TL_collectibleInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
