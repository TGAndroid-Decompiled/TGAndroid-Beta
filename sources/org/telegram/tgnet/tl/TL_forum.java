package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TL_forum {
    private TL_forum() {
    }

    public static class TL_messages_getForumTopics extends TLMethod<TLRPC.TL_messages_forumTopics> {
        public static final int constructor = -963894886;
        public Boolean closed;
        public Long icon_emoji_id;
        public int limit;
        public int offset_date;
        public int offset_id;
        public int offset_topic;
        public TLRPC.InputPeer peer;
        public String q;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            outputSerializedData.writeInt32(-963894886);
            boolean z3 = false;
            if (this.q != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(0, 1, z);
            if (this.icon_emoji_id != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            if (this.closed != null) {
                z3 = true;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z3);
            outputSerializedData.writeInt32(flag3);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(flag3, 1)) {
                outputSerializedData.writeString(this.q);
            }
            if (TLObject.hasFlag(flag3, 2)) {
                outputSerializedData.writeInt64(this.icon_emoji_id.longValue());
            }
            if (TLObject.hasFlag(flag3, 4)) {
                outputSerializedData.writeBool(this.closed.booleanValue());
            }
            outputSerializedData.writeInt32(this.offset_date);
            outputSerializedData.writeInt32(this.offset_id);
            outputSerializedData.writeInt32(this.offset_topic);
            outputSerializedData.writeInt32(this.limit);
        }

        @Override
        public TLRPC.TL_messages_forumTopics deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_messages_forumTopics.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
