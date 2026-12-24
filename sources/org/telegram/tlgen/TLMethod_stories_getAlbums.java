package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_stories_getAlbums extends TLMethod<TL_stories.Albums> {
    public long hash;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(632548039);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_stories.Albums deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.Albums.TLdeserialize(inputSerializedData, i, z);
    }
}
