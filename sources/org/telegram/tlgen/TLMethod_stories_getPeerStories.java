package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_stories_getPeerStories extends TLMethod<TL_stories.TL_stories_peerStories> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(743103056);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_stories.TL_stories_peerStories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_stories_peerStories.TLdeserialize(inputSerializedData, i, z);
    }
}
