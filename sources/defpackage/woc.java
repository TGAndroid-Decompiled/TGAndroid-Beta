package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class woc extends voc {
    public static final int constructor = 1105150972;

    @Override
    public String getName() {
        return "savedStarGift";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.name_hidden = TLObject.hasFlag(readInt32, 1);
        this.unsaved = TLObject.hasFlag(this.flags, 32);
        this.refunded = TLObject.hasFlag(this.flags, 512);
        this.can_upgrade = TLObject.hasFlag(this.flags, 1024);
        this.pinned_to_top = TLObject.hasFlag(this.flags, 4096);
        this.upgrade_separate = TLObject.hasFlag(this.flags, 131072);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.from_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.saved_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.convert_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.upgrade_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.can_export_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.transfer_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.can_transfer_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.can_resell_at = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.collection_id = Vector.deserializeInt(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.prepaid_upgrade_hash = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.drop_original_details_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            this.gift_num = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.can_craft_at = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1105150972);
        int flag = TLObject.setFlag(this.flags, 1, this.name_hidden);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.unsaved);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 512, this.refunded);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1024, this.can_upgrade);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4096, this.pinned_to_top);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 131072, this.upgrade_separate);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        this.gift.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.msg_id);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt64(this.saved_id);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.convert_stars);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt64(this.upgrade_stars);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt32(this.can_export_at);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt64(this.transfer_stars);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            outputSerializedData.writeInt32(this.can_transfer_at);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            outputSerializedData.writeInt32(this.can_resell_at);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            Vector.serializeInt(outputSerializedData, this.collection_id);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.prepaid_upgrade_hash);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt64(this.drop_original_details_stars);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            outputSerializedData.writeInt32(this.can_craft_at);
        }
    }
}
