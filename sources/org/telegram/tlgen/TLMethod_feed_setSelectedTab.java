package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_feed;
public class TLMethod_feed_setSelectedTab extends TLMethod<TL_feed.FeedSettings> {
    public boolean open_added;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-64824360);
        outputSerializedData.writeBool(this.open_added);
    }

    @Override
    public TL_feed.FeedSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.FeedSettings.TLdeserialize(inputSerializedData, i, z);
    }
}
