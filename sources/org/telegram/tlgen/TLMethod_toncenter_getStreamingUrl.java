package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_toncenter;
public class TLMethod_toncenter_getStreamingUrl extends TLMethod<TL_toncenter.streamingUrl> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-844143673);
    }

    @Override
    public TL_toncenter.streamingUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_toncenter.streamingUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
