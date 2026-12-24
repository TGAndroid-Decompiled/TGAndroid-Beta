package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_feed;
public class TLMethod_feed_getHiddenChannels extends TLMethod<TL_feed.HiddenChannels> {
    private int flags;
    public int limit;
    public String offset;
    public String query;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-310642645);
        int i = this.flags;
        if (this.query != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_feed.HiddenChannels deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.HiddenChannels.TLdeserialize(inputSerializedData, i, z);
    }
}
