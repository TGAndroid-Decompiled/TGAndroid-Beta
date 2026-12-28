package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_chatlists {

    public static class TL_chatlists_chatlistInvite_layer195 extends u6d {
        public static final int constructor = 500007837;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            this.title = tL_textWithEntities;
            tL_textWithEntities.text = inputSerializedData.readString(z);
            if ((this.flags & 1) > 0) {
                this.emoticon = inputSerializedData.readString(z);
            }
            this.peers = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
            this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
            this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(500007837);
            outputSerializedData.writeInt32(this.flags);
            this.title.serializeToStream(outputSerializedData);
            if ((this.flags & 1) > 0) {
                outputSerializedData.writeString(this.emoticon);
            }
            Vector.serialize(outputSerializedData, this.peers);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class TL_exportedChatlistInvite extends TLObject {
        public static final int constructor = 206668204;
        public int flags;
        public ArrayList<cic> peers = new ArrayList<>();
        public boolean revoked;
        public String title;
        public String url;

        public static TL_exportedChatlistInvite TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_exportedChatlistInvite tL_exportedChatlistInvite;
            if (206668204 != i) {
                tL_exportedChatlistInvite = null;
            } else {
                tL_exportedChatlistInvite = new TL_exportedChatlistInvite();
            }
            return (TL_exportedChatlistInvite) TLObject.TLdeserialize(TL_exportedChatlistInvite.class, tL_exportedChatlistInvite, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.revoked = TLObject.hasFlag(readInt32, 1);
            this.title = inputSerializedData.readString(z);
            this.url = inputSerializedData.readString(z);
            this.peers = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            int i;
            outputSerializedData.writeInt32(206668204);
            boolean z = this.revoked;
            int i2 = this.flags;
            if (z) {
                i = i2 | 1;
            } else {
                i = i2 & (-2);
            }
            this.flags = i;
            outputSerializedData.writeInt32(i);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.url);
            Vector.serialize(outputSerializedData, this.peers);
        }
    }
}
