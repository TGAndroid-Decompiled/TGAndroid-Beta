package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_stories_getStoriesArchive extends TLMethod<TL_stories.TL_stories_stories> {
    public int limit;
    public int offset_id;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1271586794);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_stories.TL_stories_stories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_stories_stories.TLdeserialize(inputSerializedData, i, z);
    }
}
