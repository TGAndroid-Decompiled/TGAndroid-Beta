package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class yzc extends rzc {
    public static final int constructor = 768691932;

    @Override
    public String getName() {
        return "stickerSet";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.archived = TLObject.hasFlag(readInt32, 2);
        this.official = TLObject.hasFlag(this.flags, 4);
        this.masks = TLObject.hasFlag(this.flags, 8);
        this.emojis = TLObject.hasFlag(this.flags, 128);
        this.text_color = TLObject.hasFlag(this.flags, 512);
        this.channel_emoji_status = TLObject.hasFlag(this.flags, 1024);
        this.creator = TLObject.hasFlag(this.flags, 2048);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.installed_date = inputSerializedData.readInt32(z);
        }
        this.id = inputSerializedData.readInt64(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.short_name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.thumbs = Vector.deserialize(inputSerializedData, new une((byte) 8), z);
            this.thumb_dc_id = inputSerializedData.readInt32(z);
            this.thumb_version = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.thumb_document_id = inputSerializedData.readInt64(z);
        }
        this.count = inputSerializedData.readInt32(z);
        this.hash = inputSerializedData.readInt32(z);
        soe.a(this);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(768691932);
        int flag = TLObject.setFlag(this.flags, 2, this.archived);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.official);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.masks);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.emojis);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 512, this.text_color);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 1024, this.channel_emoji_status);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 2048, this.creator);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.installed_date);
        }
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.short_name);
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.thumbs);
            outputSerializedData.writeInt32(this.thumb_dc_id);
            outputSerializedData.writeInt32(this.thumb_version);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt64(this.thumb_document_id);
        }
        outputSerializedData.writeInt32(this.count);
        outputSerializedData.writeInt32(this.hash);
    }
}
