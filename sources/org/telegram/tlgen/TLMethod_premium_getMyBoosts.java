package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_premium_getMyBoosts extends TLMethod<TL_stories.TL_premium_myBoosts> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(199719754);
    }

    @Override
    public TL_stories.TL_premium_myBoosts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_premium_myBoosts.TLdeserialize(inputSerializedData, i, z);
    }
}
