package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_feed;
public class TLMethod_feed_getForYou extends TLMethod<TL_feed.ForYouFeed> {
    private int flags;
    public int limit;
    public String query;
    public boolean refresh;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(867755499);
        int flag = TLObject.setFlag(this.flags, 2, this.refresh);
        this.flags = flag;
        if (this.query != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_feed.ForYouFeed deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.ForYouFeed.TLdeserialize(inputSerializedData, i, z);
    }
}
