package org.telegram.tgnet.tl;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class TL_ephemeral {

    public static class TL_editMessage extends y8e {
        public static final int constructor = 582672693;
        public int flags;
        public boolean invert_media;
        public w7c receiver_id;
        public boolean welcome;

        @Override
        public String getName() {
            return "ephemeral.editMessage";
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            outputSerializedData.writeInt32(582672693);
            int i = this.flags;
            boolean z7 = false;
            if (this.message != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.entities != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            if (this.reply_markup != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z3);
            this.flags = flag3;
            if (this.media != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 8, z4);
            this.flags = flag4;
            if (this.rich_message != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            int flag5 = TLObject.setFlag(flag4, 16, z5);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.invert_media);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.welcome);
            this.flags = flag7;
            if (this.peer != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            int flag8 = TLObject.setFlag(flag7, 128, z6);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 256, this.transcribed);
            this.flags = flag9;
            if (this.transcription_timestamps != null) {
                z7 = true;
            }
            int flag10 = TLObject.setFlag(flag9, 512, z7);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            if (TLObject.hasFlag(this.flags, 128)) {
                this.peer.serializeToStream(outputSerializedData);
            }
            this.receiver_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.message);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, this.transcription_timestamps);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.rich_message.serializeToStream(outputSerializedData);
            }
        }
    }
}
