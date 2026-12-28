package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_ephemeral {

    public static class TL_editMessage extends cxd {
        public static final int constructor = 582672693;
        public int flags;
        public boolean invert_media;
        public b9c receiver_id;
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

    public static class TL_ephemeralMessage_layer229_old extends uzb {
        public static final int constructor = -1896618863;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.out = TLObject.hasFlag(readInt32, 1);
            this.welcome = TLObject.hasFlag(this.flags, 32);
            this.invert_media = TLObject.hasFlag(this.flags, 128);
            this.id = inputSerializedData.readInt32(z);
            this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.peer_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.receiver_id = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.top_msg_id = inputSerializedData.readInt32(z);
            }
            this.date = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_to = TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.rich_message = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            outputSerializedData.writeInt32(-1896618863);
            boolean z5 = true;
            int flag = TLObject.setFlag(this.flags, 1, this.out);
            this.flags = flag;
            if (this.entities != null) {
                z = true;
            } else {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 4, z);
            this.flags = flag2;
            if (this.media != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 8, z2);
            this.flags = flag3;
            if (this.reply_markup != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 16, z3);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.welcome);
            this.flags = flag5;
            if (this.reply_to != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            int flag6 = TLObject.setFlag(flag5, 64, z4);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 128, this.invert_media);
            this.flags = flag7;
            if (this.rich_message == null) {
                z5 = false;
            }
            int flag8 = TLObject.setFlag(flag7, 256, z5);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt32(this.id);
            this.from_id.serializeToStream(outputSerializedData);
            this.peer_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.receiver_id);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.top_msg_id);
            }
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.media.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reply_markup.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.reply_to.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.rich_message.serializeToStream(outputSerializedData);
            }
        }
    }
}
