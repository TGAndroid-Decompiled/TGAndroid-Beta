package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_bots;
public class TLMethod_bots_getPopularAppBots extends TLMethod<TL_bots.popularAppBots> {
    public int limit;
    public String offset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1034878574);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_bots.popularAppBots deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_bots.popularAppBots.TLdeserialize(inputSerializedData, i, z);
    }
}
