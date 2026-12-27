package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TL_communities {

    public static class CommunityPeer extends TLObject {
        public static final int constructor = 1981030077;
        public boolean can_view_history;
        public int flags;
        public TLRPC.Peer peer;
        public boolean visible;

        public static CommunityPeer TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            CommunityPeer communityPeer;
            if (i != 1981030077) {
                communityPeer = null;
            } else {
                communityPeer = new CommunityPeer();
            }
            return (CommunityPeer) TLObject.TLdeserialize(CommunityPeer.class, communityPeer, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_view_history = TLObject.hasFlag(readInt32, 4);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.visible = inputSerializedData.readBool(z);
            }
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1981030077);
            int flag = TLObject.setFlag(this.flags, 4, this.can_view_history);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeBool(this.visible);
            }
            this.peer.serializeToStream(outputSerializedData);
        }
    }
}
