package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class TL_account {

    public static class TL_businessBotRights extends TLObject {
        public static final int constructor = -1604170505;
        public boolean change_gift_settings;
        public boolean delete_received_messages;
        public boolean delete_sent_messages;
        public boolean edit_bio;
        public boolean edit_name;
        public boolean edit_profile_photo;
        public boolean edit_username;
        public int flags;
        public boolean manage_stories;
        public boolean read_messages;
        public boolean reply;
        public boolean sell_gifts;
        public boolean transfer_and_upgrade_gifts;
        public boolean transfer_stars;
        public boolean view_gifts;

        public static TL_businessBotRights TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessBotRights tL_businessBotRights;
            if (i != -1604170505) {
                tL_businessBotRights = null;
            } else {
                tL_businessBotRights = new TL_businessBotRights();
            }
            return (TL_businessBotRights) TLObject.TLdeserialize(TL_businessBotRights.class, tL_businessBotRights, inputSerializedData, i, z);
        }

        public static TL_businessBotRights all() {
            TL_businessBotRights tL_businessBotRights = new TL_businessBotRights();
            tL_businessBotRights.reply = true;
            tL_businessBotRights.read_messages = true;
            tL_businessBotRights.delete_sent_messages = true;
            tL_businessBotRights.delete_received_messages = true;
            tL_businessBotRights.edit_name = true;
            tL_businessBotRights.edit_bio = true;
            tL_businessBotRights.edit_profile_photo = true;
            tL_businessBotRights.edit_username = true;
            tL_businessBotRights.view_gifts = true;
            tL_businessBotRights.sell_gifts = true;
            tL_businessBotRights.change_gift_settings = true;
            tL_businessBotRights.transfer_and_upgrade_gifts = true;
            tL_businessBotRights.transfer_stars = true;
            tL_businessBotRights.manage_stories = true;
            return tL_businessBotRights;
        }

        public static TL_businessBotRights clone(TL_businessBotRights tL_businessBotRights) {
            TL_businessBotRights tL_businessBotRights2 = new TL_businessBotRights();
            tL_businessBotRights2.reply = tL_businessBotRights.reply;
            tL_businessBotRights2.read_messages = tL_businessBotRights.read_messages;
            tL_businessBotRights2.delete_sent_messages = tL_businessBotRights.delete_sent_messages;
            tL_businessBotRights2.delete_received_messages = tL_businessBotRights.delete_received_messages;
            tL_businessBotRights2.edit_name = tL_businessBotRights.edit_name;
            tL_businessBotRights2.edit_bio = tL_businessBotRights.edit_bio;
            tL_businessBotRights2.edit_profile_photo = tL_businessBotRights.edit_profile_photo;
            tL_businessBotRights2.edit_username = tL_businessBotRights.edit_username;
            tL_businessBotRights2.view_gifts = tL_businessBotRights.view_gifts;
            tL_businessBotRights2.sell_gifts = tL_businessBotRights.sell_gifts;
            tL_businessBotRights2.change_gift_settings = tL_businessBotRights.change_gift_settings;
            tL_businessBotRights2.transfer_and_upgrade_gifts = tL_businessBotRights.transfer_and_upgrade_gifts;
            tL_businessBotRights2.transfer_stars = tL_businessBotRights.transfer_stars;
            tL_businessBotRights2.manage_stories = tL_businessBotRights.manage_stories;
            return tL_businessBotRights2;
        }

        public static TL_businessBotRights makeDefault() {
            TL_businessBotRights tL_businessBotRights = new TL_businessBotRights();
            tL_businessBotRights.reply = true;
            tL_businessBotRights.read_messages = true;
            tL_businessBotRights.delete_sent_messages = true;
            tL_businessBotRights.delete_received_messages = true;
            tL_businessBotRights.edit_name = false;
            tL_businessBotRights.edit_bio = false;
            tL_businessBotRights.edit_profile_photo = false;
            tL_businessBotRights.edit_username = false;
            tL_businessBotRights.view_gifts = false;
            tL_businessBotRights.sell_gifts = false;
            tL_businessBotRights.change_gift_settings = false;
            tL_businessBotRights.transfer_and_upgrade_gifts = false;
            tL_businessBotRights.transfer_stars = false;
            tL_businessBotRights.manage_stories = false;
            return tL_businessBotRights;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof TL_businessBotRights)) {
                return false;
            }
            TL_businessBotRights tL_businessBotRights = (TL_businessBotRights) obj;
            if (this.reply != tL_businessBotRights.reply || this.read_messages != tL_businessBotRights.read_messages || this.delete_sent_messages != tL_businessBotRights.delete_sent_messages || this.delete_received_messages != tL_businessBotRights.delete_received_messages || this.edit_name != tL_businessBotRights.edit_name || this.edit_bio != tL_businessBotRights.edit_bio || this.edit_profile_photo != tL_businessBotRights.edit_profile_photo || this.edit_username != tL_businessBotRights.edit_username || this.view_gifts != tL_businessBotRights.view_gifts || this.sell_gifts != tL_businessBotRights.sell_gifts || this.change_gift_settings != tL_businessBotRights.change_gift_settings || this.transfer_and_upgrade_gifts != tL_businessBotRights.transfer_and_upgrade_gifts || this.transfer_stars != tL_businessBotRights.transfer_stars || this.manage_stories != tL_businessBotRights.manage_stories) {
                return false;
            }
            return true;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.reply = TLObject.hasFlag(readInt32, 1);
            this.read_messages = TLObject.hasFlag(this.flags, 2);
            this.delete_sent_messages = TLObject.hasFlag(this.flags, 4);
            this.delete_received_messages = TLObject.hasFlag(this.flags, 8);
            this.edit_name = TLObject.hasFlag(this.flags, 16);
            this.edit_bio = TLObject.hasFlag(this.flags, 32);
            this.edit_profile_photo = TLObject.hasFlag(this.flags, 64);
            this.edit_username = TLObject.hasFlag(this.flags, 128);
            this.view_gifts = TLObject.hasFlag(this.flags, 256);
            this.sell_gifts = TLObject.hasFlag(this.flags, 512);
            this.change_gift_settings = TLObject.hasFlag(this.flags, 1024);
            this.transfer_and_upgrade_gifts = TLObject.hasFlag(this.flags, 2048);
            this.transfer_stars = TLObject.hasFlag(this.flags, 4096);
            this.manage_stories = TLObject.hasFlag(this.flags, 8192);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1604170505);
            int flag = TLObject.setFlag(this.flags, 1, this.reply);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.read_messages);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.delete_sent_messages);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.delete_received_messages);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.edit_name);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32, this.edit_bio);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 64, this.edit_profile_photo);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 128, this.edit_username);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 256, this.view_gifts);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 512, this.sell_gifts);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 1024, this.change_gift_settings);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 2048, this.transfer_and_upgrade_gifts);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 4096, this.transfer_stars);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, 8192, this.manage_stories);
            this.flags = flag14;
            outputSerializedData.writeInt32(flag14);
        }
    }

    public static class TL_inputBusinessAwayMessage extends TLObject {
        public static final int constructor = -2094959136;
        public int flags;
        public boolean offline_only;
        public g2c recipients;
        public rrb schedule;
        public int shortcut_id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            g2c g2cVar;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.offline_only = TLObject.hasFlag(readInt32, 1);
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.schedule = rrb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            int readInt322 = inputSerializedData.readInt32(z);
            if (1871393450 != readInt322) {
                g2cVar = null;
            } else {
                g2cVar = new g2c();
            }
            this.recipients = (g2c) TLObject.TLdeserialize("inputBusinessRecipients", g2cVar, inputSerializedData, readInt322, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            int i;
            outputSerializedData.writeInt32(-2094959136);
            boolean z = this.offline_only;
            int i2 = this.flags;
            if (z) {
                i = i2 | 1;
            } else {
                i = i2 & 1;
            }
            this.flags = i;
            outputSerializedData.writeInt32(i);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.schedule.serializeToStream(outputSerializedData);
            this.recipients.serializeToStream(outputSerializedData);
        }
    }
}
