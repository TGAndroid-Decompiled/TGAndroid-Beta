package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_feed;
public class TLMethod_feed_getInterestCategories extends TLMethod<TL_feed.InterestCategories> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1166402118);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_feed.InterestCategories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.InterestCategories.TLdeserialize(inputSerializedData, i, z);
    }
}
