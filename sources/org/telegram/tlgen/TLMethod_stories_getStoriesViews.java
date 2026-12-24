package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_stories_getStoriesViews extends TLMethod<TL_stories.TL_stories_storyViews> {
    public ArrayList<Integer> id = new ArrayList<>();
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(685862088);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }

    @Override
    public TL_stories.TL_stories_storyViews deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_stories_storyViews.TLdeserialize(inputSerializedData, i, z);
    }
}
