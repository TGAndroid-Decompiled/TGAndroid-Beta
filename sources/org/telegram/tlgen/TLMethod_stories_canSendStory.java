package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_stories_canSendStory extends TLMethod<TL_stories.canSendStoryCount> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(820732912);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_stories.canSendStoryCount deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.canSendStoryCount.TLdeserialize(inputSerializedData, i, z);
    }
}
