package org.telegram.tgnet.tl;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_account {

    public static class EmojiStatuses extends TLObject {
        public long hash;
        public ArrayList<TLRPC.EmojiStatus> statuses = new ArrayList<>();

        public static EmojiStatuses TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_emojiStatuses;
            if (i != -1866176559) {
                if (i != -796072379) {
                    tL_emojiStatuses = null;
                } else {
                    tL_emojiStatuses = new TL_emojiStatusesNotModified();
                }
            } else {
                tL_emojiStatuses = new TL_emojiStatuses();
            }
            return (EmojiStatuses) TLObject.TLdeserialize(EmojiStatuses.class, tL_emojiStatuses, inputSerializedData, i, z);
        }
    }

    public static class InputPasskeyResponse extends TLObject {
        public static InputPasskeyResponse TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject inputpasskeyresponselogin;
            if (i != -1021329078) {
                if (i != 1046713180) {
                    inputpasskeyresponselogin = null;
                } else {
                    inputpasskeyresponselogin = new inputPasskeyResponseRegister();
                }
            } else {
                inputpasskeyresponselogin = new inputPasskeyResponseLogin();
            }
            return (InputPasskeyResponse) TLObject.TLdeserialize(InputPasskeyResponse.class, inputpasskeyresponselogin, inputSerializedData, i, z);
        }
    }

    public static class Password extends TLObject {
        public n6c current_algo;
        public String email_unconfirmed_pattern;
        public int flags;
        public boolean has_password;
        public boolean has_recovery;
        public boolean has_secure_values;
        public String hint;
        public String login_email_pattern;
        public n6c new_algo;
        public w7c new_secure_algo;
        public int pending_reset_date;
        public byte[] secure_random;
        public byte[] srp_B;
        public long srp_id;

        public static Password TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_password;
            if (i != -1787080453) {
                if (i != 408623183) {
                    tL_password = null;
                } else {
                    tL_password = new TL_password_layer144();
                }
            } else {
                tL_password = new TL_password();
            }
            return (Password) TLObject.TLdeserialize(Password.class, tL_password, inputSerializedData, i, z);
        }
    }

    public static class RequirementToContact extends TLObject {
        public static RequirementToContact TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject requirementtocontactpaidmessages;
            if (i != -1258914157) {
                if (i != -444472087) {
                    if (i != 84580409) {
                        requirementtocontactpaidmessages = null;
                    } else {
                        requirementtocontactpaidmessages = new requirementToContactEmpty();
                    }
                } else {
                    requirementtocontactpaidmessages = new requirementToContactPremium();
                }
            } else {
                requirementtocontactpaidmessages = new requirementToContactPaidMessages();
            }
            return (RequirementToContact) TLObject.TLdeserialize(RequirementToContact.class, requirementtocontactpaidmessages, inputSerializedData, i, z);
        }
    }

    public static class SavedMusicIds extends TLObject {
        public ArrayList<Long> ids = new ArrayList<>();

        public static SavedMusicIds TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_savedMusicIds;
            if (i != -1718786506) {
                if (i != 1338514798) {
                    tL_savedMusicIds = null;
                } else {
                    tL_savedMusicIds = new TL_savedMusicIdsNotModified();
                }
            } else {
                tL_savedMusicIds = new TL_savedMusicIds();
            }
            return (SavedMusicIds) TLObject.TLdeserialize(SavedMusicIds.class, tL_savedMusicIds, inputSerializedData, i, z);
        }
    }

    public static class TL_birthday extends TLObject {
        public static final int constructor = 1821253126;
        public int day;
        public int flags;
        public int month;
        public int year;

        public static TL_birthday TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_birthday tL_birthday;
            if (i != 1821253126) {
                tL_birthday = null;
            } else {
                tL_birthday = new TL_birthday();
            }
            return (TL_birthday) TLObject.TLdeserialize(TL_birthday.class, tL_birthday, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.day = inputSerializedData.readInt32(z);
            this.month = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.year = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1821253126);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.day);
            outputSerializedData.writeInt32(this.month);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.year);
            }
        }
    }

    public static class TL_businessBotRecipients extends TLObject {
        public static final int constructor = -1198722189;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<Long> users = new ArrayList<>();
        public ArrayList<Long> exclude_users = new ArrayList<>();

        public static TL_businessBotRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessBotRecipients tL_businessBotRecipients;
            if (i != -1198722189) {
                tL_businessBotRecipients = null;
            } else {
                tL_businessBotRecipients = new TL_businessBotRecipients();
            }
            return (TL_businessBotRecipients) TLObject.TLdeserialize(TL_businessBotRecipients.class, tL_businessBotRecipients, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserializeLong(inputSerializedData, z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.exclude_users = Vector.deserializeLong(inputSerializedData, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1198722189);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serializeLong(outputSerializedData, this.users);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                Vector.serializeLong(outputSerializedData, this.exclude_users);
            }
        }
    }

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

    public static class TL_businessChatLink extends TLObject {
        public static final int constructor = -1263638929;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public int flags;
        public String link;
        public String message;
        public String title;
        public int views;

        public static TL_businessChatLink TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessChatLink tL_businessChatLink;
            if (-1263638929 != i) {
                tL_businessChatLink = null;
            } else {
                tL_businessChatLink = new TL_businessChatLink();
            }
            return (TL_businessChatLink) TLObject.TLdeserialize(TL_businessChatLink.class, tL_businessChatLink, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.link = inputSerializedData.readString(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.entities = Vector.deserialize(inputSerializedData, new gc7((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.title = inputSerializedData.readString(z);
            }
            this.views = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1263638929);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.link);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.title);
            }
            outputSerializedData.writeInt32(this.views);
        }
    }

    public static class TL_businessIntro extends TLObject {
        public static final int constructor = 1510606445;
        public String description;
        public int flags;
        public TLRPC.Document sticker;
        public String title;

        public static TL_businessIntro TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessIntro tL_businessIntro;
            if (i != 1510606445) {
                tL_businessIntro = null;
            } else {
                tL_businessIntro = new TL_businessIntro();
            }
            return (TL_businessIntro) TLObject.TLdeserialize(TL_businessIntro.class, tL_businessIntro, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1510606445);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_businessRecipients extends TLObject {
        public static final int constructor = 554733559;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<Long> users = new ArrayList<>();

        public static TL_businessRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessRecipients tL_businessRecipients;
            if (i != 554733559) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = new TL_businessRecipients();
            }
            return (TL_businessRecipients) TLObject.TLdeserialize(TL_businessRecipients.class, tL_businessRecipients, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserializeLong(inputSerializedData, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(554733559);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serializeLong(outputSerializedData, this.users);
            }
        }
    }

    public static class TL_connectedBot extends TLObject {
        public static final int constructor = 54448129;
        public long bot_id;
        public int date;
        public String device;
        public int flags;
        public String location;
        public TL_businessBotRecipients recipients;
        public TL_businessBotRights rights;

        public static TL_connectedBot TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_connectedBot tL_connectedBot;
            if (i != 54448129) {
                tL_connectedBot = null;
            } else {
                tL_connectedBot = new TL_connectedBot();
            }
            return (TL_connectedBot) TLObject.TLdeserialize(TL_connectedBot.class, tL_connectedBot, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.bot_id = inputSerializedData.readInt64(z);
            this.recipients = TL_businessBotRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.rights = TL_businessBotRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.device = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.location = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(54448129);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.bot_id);
            this.recipients.serializeToStream(outputSerializedData);
            this.rights.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.device);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.date);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.location);
            }
        }
    }

    public static class TL_emojiStatuses extends EmojiStatuses {
        public static final int constructor = -1866176559;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.statuses = Vector.deserialize(inputSerializedData, new cld((byte) 10), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1866176559);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.statuses);
        }
    }

    public static class TL_emojiStatusesNotModified extends EmojiStatuses {
        public static final int constructor = -796072379;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-796072379);
        }
    }

    public static class TL_inputBusinessAwayMessage extends TLObject {
        public static final int constructor = -2094959136;
        public int flags;
        public boolean offline_only;
        public TL_inputBusinessRecipients recipients;
        public s1c schedule;
        public int shortcut_id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.offline_only = TLObject.hasFlag(readInt32, 1);
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.schedule = s1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.recipients = TL_inputBusinessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    public static class TL_inputBusinessBotRecipients extends TLObject {
        public static final int constructor = -991587810;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<TLRPC.InputUser> users = new ArrayList<>();
        public ArrayList<TLRPC.InputUser> exclude_users = new ArrayList<>();

        public static TL_inputBusinessBotRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_inputBusinessBotRecipients tL_inputBusinessBotRecipients;
            if (i != -991587810) {
                tL_inputBusinessBotRecipients = null;
            } else {
                tL_inputBusinessBotRecipients = new TL_inputBusinessBotRecipients();
            }
            return (TL_inputBusinessBotRecipients) TLObject.TLdeserialize(TL_inputBusinessBotRecipients.class, tL_inputBusinessBotRecipients, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserialize(inputSerializedData, new akd((byte) 29), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.exclude_users = Vector.deserialize(inputSerializedData, new akd((byte) 29), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-991587810);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.users);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                Vector.serialize(outputSerializedData, this.exclude_users);
            }
        }
    }

    public static class TL_inputBusinessChatLink extends TLObject {
        public static final int constructor = 292003751;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public int flags;
        public String message;
        public String title;

        public static TL_inputBusinessChatLink TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_inputBusinessChatLink tL_inputBusinessChatLink;
            if (292003751 != i) {
                tL_inputBusinessChatLink = null;
            } else {
                tL_inputBusinessChatLink = new TL_inputBusinessChatLink();
            }
            return (TL_inputBusinessChatLink) TLObject.TLdeserialize(TL_inputBusinessChatLink.class, tL_inputBusinessChatLink, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.entities = Vector.deserialize(inputSerializedData, new gc7((byte) 28), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.title = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(292003751);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.title);
            }
        }
    }

    public static class TL_inputBusinessIntro extends TLObject {
        public static final int constructor = 163867085;
        public String description;
        public int flags;
        public TLRPC.InputDocument sticker;
        public String title;

        public static TL_inputBusinessIntro TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_inputBusinessIntro tL_inputBusinessIntro;
            if (i != 163867085) {
                tL_inputBusinessIntro = null;
            } else {
                tL_inputBusinessIntro = new TL_inputBusinessIntro();
            }
            return (TL_inputBusinessIntro) TLObject.TLdeserialize(TL_inputBusinessIntro.class, tL_inputBusinessIntro, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.title = inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker = TLRPC.InputDocument.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(163867085);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.description);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sticker.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_inputBusinessRecipients extends TLObject {
        public static final int constructor = 1871393450;
        public boolean contacts;
        public boolean exclude_selected;
        public boolean existing_chats;
        public int flags;
        public boolean new_chats;
        public boolean non_contacts;
        public ArrayList<TLRPC.InputUser> users = new ArrayList<>();

        public static TL_inputBusinessRecipients TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_inputBusinessRecipients tL_inputBusinessRecipients;
            if (i != 1871393450) {
                tL_inputBusinessRecipients = null;
            } else {
                tL_inputBusinessRecipients = new TL_inputBusinessRecipients();
            }
            return (TL_inputBusinessRecipients) TLObject.TLdeserialize(TL_inputBusinessRecipients.class, tL_inputBusinessRecipients, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.existing_chats = TLObject.hasFlag(readInt32, 1);
            this.new_chats = TLObject.hasFlag(this.flags, 2);
            this.contacts = TLObject.hasFlag(this.flags, 4);
            this.non_contacts = TLObject.hasFlag(this.flags, 8);
            this.exclude_selected = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 16)) {
                this.users = Vector.deserialize(inputSerializedData, new akd((byte) 29), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1871393450);
            int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.users);
            }
        }
    }

    public static class TL_password extends Password {
        public static final int constructor = -1787080453;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_recovery = TLObject.hasFlag(readInt32, 1);
            this.has_secure_values = TLObject.hasFlag(this.flags, 2);
            this.has_password = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo = n6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_B = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.hint = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.email_unconfirmed_pattern = inputSerializedData.readString(z);
            }
            this.new_algo = n6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_secure_algo = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.secure_random = inputSerializedData.readByteArray(z);
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pending_reset_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.login_email_pattern = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1787080453);
            int flag = TLObject.setFlag(this.flags, 1, this.has_recovery);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.has_secure_values);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.has_password);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeByteArray(this.srp_B);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.srp_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.hint);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.email_unconfirmed_pattern);
            }
            this.new_algo.serializeToStream(outputSerializedData);
            this.new_secure_algo.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.secure_random);
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pending_reset_date);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.login_email_pattern);
            }
        }
    }

    public static class TL_password_layer144 extends Password {
        public static final int constructor = 408623183;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_recovery = TLObject.hasFlag(readInt32, 1);
            this.has_secure_values = TLObject.hasFlag(this.flags, 2);
            this.has_password = TLObject.hasFlag(this.flags, 4);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo = n6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_B = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.srp_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.hint = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.email_unconfirmed_pattern = inputSerializedData.readString(z);
            }
            this.new_algo = n6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_secure_algo = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.secure_random = inputSerializedData.readByteArray(z);
            if (TLObject.hasFlag(this.flags, 32)) {
                this.pending_reset_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(408623183);
            int flag = TLObject.setFlag(this.flags, 1, this.has_recovery);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.has_secure_values);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.has_password);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.current_algo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeByteArray(this.srp_B);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.srp_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.hint);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.email_unconfirmed_pattern);
            }
            this.new_algo.serializeToStream(outputSerializedData);
            this.new_secure_algo.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.secure_random);
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.pending_reset_date);
            }
        }
    }

    public static class TL_reactionsNotifySettings extends TLObject {
        public static final int constructor = 1910827608;
        public int flags;
        public j7c messages_notify_from;
        public j7c poll_votes_notify_from;
        public boolean show_previews;
        public c6c sound;
        public j7c stories_notify_from;

        public static TL_reactionsNotifySettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_reactionsNotifySettings tL_reactionsNotifySettings;
            if (1910827608 != i) {
                tL_reactionsNotifySettings = null;
            } else {
                tL_reactionsNotifySettings = new TL_reactionsNotifySettings();
            }
            return (TL_reactionsNotifySettings) TLObject.TLdeserialize(TL_reactionsNotifySettings.class, tL_reactionsNotifySettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.messages_notify_from = j7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stories_notify_from = j7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.poll_votes_notify_from = j7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.sound = c6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.show_previews = inputSerializedData.readBool(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1910827608);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.messages_notify_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stories_notify_from.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.poll_votes_notify_from.serializeToStream(outputSerializedData);
            }
            this.sound.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.show_previews);
        }
    }

    public static class TL_savedMusicIds extends SavedMusicIds {
        public static final int constructor = -1718786506;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.ids = Vector.deserializeLong(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1718786506);
            Vector.serializeLong(outputSerializedData, this.ids);
        }
    }

    public static class TL_savedMusicIdsNotModified extends SavedMusicIds {
        public static final int constructor = 1338514798;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1338514798);
        }
    }

    public static class TL_webBrowserSettings extends WebBrowserSettings {
        public static final int constructor = 2045480115;
        public boolean display_close_button;
        public int flags;
        public long hash;
        public boolean open_external_browser;
        public ArrayList<WebDomainException> external_exceptions = new ArrayList<>();
        public ArrayList<WebDomainException> inapp_exceptions = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.open_external_browser = TLObject.hasFlag(readInt32, 1);
            this.display_close_button = TLObject.hasFlag(this.flags, 2);
            this.external_exceptions = Vector.deserialize(inputSerializedData, new cld((byte) 11), z);
            this.inapp_exceptions = Vector.deserialize(inputSerializedData, new cld((byte) 11), z);
            this.hash = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2045480115);
            int flag = TLObject.setFlag(this.flags, 1, this.open_external_browser);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.display_close_button);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            Vector.serialize(outputSerializedData, this.external_exceptions);
            Vector.serialize(outputSerializedData, this.inapp_exceptions);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static abstract class WebBrowserSettings extends TLObject {
        public static WebBrowserSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (WebBrowserSettings) TLObject.TLdeserialize(WebBrowserSettings.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static WebBrowserSettings fromConstructor(int i) {
            if (i != -1021538482) {
                if (i != 2045480115) {
                    return null;
                }
                return new TL_webBrowserSettings();
            }
            return new TL_webBrowserSettingsNotModified();
        }
    }

    public static class WebDomainException extends TLObject {
        public static final int constructor = -1824741993;
        public String domain;
        public long favicon;
        public int flags;
        public String title;
        public String url;

        public static WebDomainException TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            WebDomainException webDomainException;
            if (i != -1824741993) {
                webDomainException = null;
            } else {
                webDomainException = new WebDomainException();
            }
            return (WebDomainException) TLObject.TLdeserialize(WebDomainException.class, webDomainException, inputSerializedData, i, z);
        }

        public static boolean equalsByDomain(WebDomainException webDomainException, WebDomainException webDomainException2) {
            if (webDomainException == webDomainException2) {
                return true;
            }
            if (webDomainException != null && webDomainException2 != null) {
                return TextUtils.equals(webDomainException.domain.toLowerCase(), webDomainException2.domain.toLowerCase());
            }
            return false;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.domain = inputSerializedData.readString(z);
            this.url = inputSerializedData.readString(z);
            this.title = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.favicon = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1824741993);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.domain);
            outputSerializedData.writeString(this.url);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.favicon);
            }
        }
    }

    public static class authorizationForm extends TLObject {
        public static final int constructor = -1389486888;
        public int flags;
        public String privacy_policy_url;
        public ArrayList<d8c> required_types = new ArrayList<>();
        public ArrayList<TLRPC.TL_secureValue> values = new ArrayList<>();
        public ArrayList<h8c> errors = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static authorizationForm TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            authorizationForm authorizationform;
            if (-1389486888 != i) {
                authorizationform = null;
            } else {
                authorizationform = new authorizationForm();
            }
            return (authorizationForm) TLObject.TLdeserialize(authorizationForm.class, authorizationform, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.required_types = Vector.deserialize(inputSerializedData, new cld((byte) 12), z);
            this.values = Vector.deserialize(inputSerializedData, new cld((byte) 13), z);
            this.errors = Vector.deserialize(inputSerializedData, new cld((byte) 14), z);
            this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.privacy_policy_url = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1389486888);
            outputSerializedData.writeInt32(this.flags);
            Vector.serialize(outputSerializedData, this.required_types);
            Vector.serialize(outputSerializedData, this.values);
            Vector.serialize(outputSerializedData, this.errors);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.privacy_policy_url);
            }
        }
    }

    public static class authorizations extends TLObject {
        public static final int constructor = 1275039392;
        public int authorization_ttl_days;
        public ArrayList<TLRPC.TL_authorization> authorizations = new ArrayList<>();

        public static authorizations TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            authorizations authorizationsVar;
            if (1275039392 != i) {
                authorizationsVar = null;
            } else {
                authorizationsVar = new authorizations();
            }
            return (authorizations) TLObject.TLdeserialize(authorizations.class, authorizationsVar, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.authorization_ttl_days = inputSerializedData.readInt32(z);
            this.authorizations = Vector.deserialize(inputSerializedData, new cld((byte) 15), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1275039392);
            outputSerializedData.writeInt32(this.authorization_ttl_days);
            Vector.serialize(outputSerializedData, this.authorizations);
        }
    }

    public static class inputPasskeyCredentialPublicKey extends TLObject {
        public static final int constructor = 1009235855;
        public String id;
        public String raw_id;
        public InputPasskeyResponse response;

        public static inputPasskeyCredentialPublicKey TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey;
            if (i != 1009235855) {
                inputpasskeycredentialpublickey = null;
            } else {
                inputpasskeycredentialpublickey = new inputPasskeyCredentialPublicKey();
            }
            return (inputPasskeyCredentialPublicKey) TLObject.TLdeserialize(inputPasskeyCredentialPublicKey.class, inputpasskeycredentialpublickey, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readString(z);
            this.raw_id = inputSerializedData.readString(z);
            this.response = InputPasskeyResponse.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1009235855);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeString(this.raw_id);
            this.response.serializeToStream(outputSerializedData);
        }
    }

    public static class inputPasskeyResponseLogin extends InputPasskeyResponse {
        public static final int constructor = -1021329078;
        public byte[] authenticator_data;
        public l2c client_data;
        public byte[] signature;
        public String user_handle;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.client_data = l2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.authenticator_data = inputSerializedData.readByteArray(z);
            this.signature = inputSerializedData.readByteArray(z);
            this.user_handle = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1021329078);
            this.client_data.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.authenticator_data);
            outputSerializedData.writeByteArray(this.signature);
            outputSerializedData.writeString(this.user_handle);
        }
    }

    public static class inputPasskeyResponseRegister extends InputPasskeyResponse {
        public static final int constructor = 1046713180;
        public byte[] attestation_object;
        public l2c client_data;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.client_data = l2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.attestation_object = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1046713180);
            this.client_data.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.attestation_object);
        }
    }

    public static class inputSimBindDiagnosticEvent extends TLObject {
        public static final int constructor = -900221194;
        public int active_subscription_count;
        public int background_seconds;
        public int cached_state_age_seconds;
        public int check_duration_ms;
        public int client_date;
        public String code_entry;
        public String correlation_id;
        public String event_id;
        public int flags;
        public String last_server_outcome;
        public int local_bound_subscription_id;
        public String network;
        public String reason;
        public String retriever_error;
        public String retriever_result;
        public inputSimInfo sim;
        public boolean sim_changed;
        public boolean sim_present;
        public ArrayList<inputSimBindDiagnosticSubscription> subscriptions;
        public String trigger;
        public String ui_event;

        public static inputSimBindDiagnosticEvent TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
            if (-900221194 != i) {
                inputsimbinddiagnosticevent = null;
            } else {
                inputsimbinddiagnosticevent = new inputSimBindDiagnosticEvent();
            }
            return (inputSimBindDiagnosticEvent) TLObject.TLdeserialize(inputSimBindDiagnosticEvent.class, inputsimbinddiagnosticevent, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.sim_present = TLObject.hasFlag(readInt32, 2048);
            this.sim_changed = TLObject.hasFlag(this.flags, 4096);
            this.event_id = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.correlation_id = inputSerializedData.readString(z);
            }
            this.trigger = inputSerializedData.readString(z);
            this.network = inputSerializedData.readString(z);
            this.client_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscriptions = Vector.deserialize(inputSerializedData, new cld((byte) 16), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.active_subscription_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.background_seconds = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.check_duration_ms = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.reason = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.ui_event = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.local_bound_subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.code_entry = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.retriever_result = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.retriever_error = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.cached_state_age_seconds = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.last_server_outcome = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.sim = inputSimInfo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            outputSerializedData.writeInt32(-900221194);
            int flag = TLObject.setFlag(this.flags, 2048, this.sim_present);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4096, this.sim_changed);
            this.flags = flag2;
            boolean z9 = false;
            if (this.correlation_id != null) {
                z = true;
            } else {
                z = false;
            }
            int flag3 = TLObject.setFlag(flag2, 16384, z);
            this.flags = flag3;
            if (this.subscriptions != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 1, z2);
            this.flags = flag4;
            if (this.reason != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag5 = TLObject.setFlag(flag4, 16, z3);
            this.flags = flag5;
            if (this.ui_event != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            int flag6 = TLObject.setFlag(flag5, 32, z4);
            this.flags = flag6;
            if (this.code_entry != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            int flag7 = TLObject.setFlag(flag6, 128, z5);
            this.flags = flag7;
            if (this.retriever_result != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            int flag8 = TLObject.setFlag(flag7, 256, z6);
            this.flags = flag8;
            if (this.retriever_error != null) {
                z7 = true;
            } else {
                z7 = false;
            }
            int flag9 = TLObject.setFlag(flag8, 32768, z7);
            this.flags = flag9;
            if (this.last_server_outcome != null) {
                z8 = true;
            } else {
                z8 = false;
            }
            int flag10 = TLObject.setFlag(flag9, 1024, z8);
            this.flags = flag10;
            if (this.sim != null) {
                z9 = true;
            }
            int flag11 = TLObject.setFlag(flag10, 8192, z9);
            this.flags = flag11;
            outputSerializedData.writeInt32(flag11);
            outputSerializedData.writeString(this.event_id);
            if (TLObject.hasFlag(this.flags, 16384)) {
                outputSerializedData.writeString(this.correlation_id);
            }
            outputSerializedData.writeString(this.trigger);
            outputSerializedData.writeString(this.network);
            outputSerializedData.writeInt32(this.client_date);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.subscriptions);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.active_subscription_count);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.background_seconds);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.check_duration_ms);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeString(this.reason);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.ui_event);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeInt32(this.local_bound_subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeString(this.code_entry);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeString(this.retriever_result);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeString(this.retriever_error);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.cached_state_age_seconds);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                outputSerializedData.writeString(this.last_server_outcome);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.sim.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class inputSimBindDiagnosticSubscription extends TLObject {
        public static final int constructor = 619505180;
        public int flags;
        public String home_mcc_mnc;
        public int sim_state;
        public int slot_index;
        public int subscription_id;

        public static inputSimBindDiagnosticSubscription TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            inputSimBindDiagnosticSubscription inputsimbinddiagnosticsubscription;
            if (619505180 != i) {
                inputsimbinddiagnosticsubscription = null;
            } else {
                inputsimbinddiagnosticsubscription = new inputSimBindDiagnosticSubscription();
            }
            return (inputSimBindDiagnosticSubscription) TLObject.TLdeserialize(inputSimBindDiagnosticSubscription.class, inputsimbinddiagnosticsubscription, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.subscription_id = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.slot_index = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.sim_state = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.home_mcc_mnc = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(619505180);
            int i = this.flags;
            if (this.home_mcc_mnc != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 4, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32(this.subscription_id);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.slot_index);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.sim_state);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.home_mcc_mnc);
            }
        }
    }

    public static class inputSimInfo extends TLObject {
        public static final int constructor = -1435250689;
        public boolean ambiguous;
        public String carrier;
        public int flags;
        public String ios_token;
        public int subscription_id;

        public static inputSimInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            inputSimInfo inputsiminfo;
            if (-1435250689 != i) {
                inputsiminfo = null;
            } else {
                inputsiminfo = new inputSimInfo();
            }
            return (inputSimInfo) TLObject.TLdeserialize(inputSimInfo.class, inputsiminfo, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.ambiguous = TLObject.hasFlag(readInt32, 2);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.carrier = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.ios_token = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1435250689);
            int flag = TLObject.setFlag(this.flags, 2, this.ambiguous);
            this.flags = flag;
            boolean z2 = false;
            if (this.carrier != null) {
                z = true;
            } else {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 4, z);
            this.flags = flag2;
            if (this.ios_token != null) {
                z2 = true;
            }
            int flag3 = TLObject.setFlag(flag2, 8, z2);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.carrier);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.ios_token);
            }
        }
    }

    public static class inputSimSlot extends TLObject {
        public static final int constructor = 2062611199;
        public String carrier;
        public boolean data_default;
        public boolean embedded;
        public int flags;
        public String home_mcc_mnc;
        public boolean number_matches;
        public boolean number_readable;
        public int sim_state;
        public int slot_index;
        public int subscription_id;

        public static inputSimSlot TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            inputSimSlot inputsimslot;
            if (2062611199 != i) {
                inputsimslot = null;
            } else {
                inputsimslot = new inputSimSlot();
            }
            return (inputSimSlot) TLObject.TLdeserialize(inputSimSlot.class, inputsimslot, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.embedded = TLObject.hasFlag(readInt32, 2);
            this.number_readable = TLObject.hasFlag(this.flags, 16);
            this.number_matches = TLObject.hasFlag(this.flags, 32);
            this.data_default = TLObject.hasFlag(this.flags, 64);
            this.slot_index = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 128)) {
                this.sim_state = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.home_mcc_mnc = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.carrier = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(2062611199);
            int flag = TLObject.setFlag(this.flags, 2, this.embedded);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.number_readable);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 32, this.number_matches);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 64, this.data_default);
            this.flags = flag4;
            boolean z2 = false;
            if (this.home_mcc_mnc != null) {
                z = true;
            } else {
                z = false;
            }
            int flag5 = TLObject.setFlag(flag4, 4, z);
            this.flags = flag5;
            if (this.carrier != null) {
                z2 = true;
            }
            int flag6 = TLObject.setFlag(flag5, 8, z2);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeInt32(this.slot_index);
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeInt32(this.sim_state);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.home_mcc_mnc);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.carrier);
            }
        }
    }

    public static class inputSimStatus extends TLObject {
        public static final int constructor = -1093926184;
        public int active_subscription_count;
        public boolean ambiguous;
        public int check_date;
        public a5c env;
        public int flags;
        public boolean fresh;
        public String ios_auth_status;
        public String ios_hint;
        public int matched_subscription_id;
        public boolean permission_prompted;
        public long seq;
        public ArrayList<inputSimSlot> slots;
        public w8c status;
        public String trigger;

        public static inputSimStatus TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            inputSimStatus inputsimstatus;
            if (-1093926184 != i) {
                inputsimstatus = null;
            } else {
                inputsimstatus = new inputSimStatus();
            }
            return (inputSimStatus) TLObject.TLdeserialize(inputSimStatus.class, inputsimstatus, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            w8c w8cVar;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.fresh = TLObject.hasFlag(readInt32, 1);
            this.ambiguous = TLObject.hasFlag(this.flags, 4);
            this.permission_prompted = TLObject.hasFlag(this.flags, 256);
            int readInt322 = inputSerializedData.readInt32(z);
            TLObject tLObject = null;
            switch (readInt322) {
                case -2102227530:
                    w8cVar = w8c.simMatchStatusSimMissing;
                    break;
                case 49415304:
                    w8cVar = w8c.simMatchStatusNoNumberOnSim;
                    break;
                case 199010177:
                    w8cVar = w8c.simMatchStatusNoPermission;
                    break;
                case 924559884:
                    w8cVar = w8c.simMatchStatusUnsupported;
                    break;
                case 1386872376:
                    w8cVar = w8c.simMatchStatusMatched;
                    break;
                case 1682022436:
                    w8cVar = w8c.simMatchStatusNumberMismatch;
                    break;
                default:
                    w8cVar = null;
                    break;
            }
            if (w8cVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "SimMatchStatus", readInt322, z);
            }
            this.status = w8cVar;
            this.trigger = inputSerializedData.readString(z);
            this.seq = inputSerializedData.readInt64(z);
            this.check_date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.matched_subscription_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.slots = Vector.deserialize(inputSerializedData, new cld((byte) 17), z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.active_subscription_count = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                int readInt323 = inputSerializedData.readInt32(z);
                if (1799126836 == readInt323) {
                    tLObject = new TLObject();
                }
                this.env = (a5c) TLObject.TLdeserialize("inputSimEnvironment", tLObject, inputSerializedData, readInt323, z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.ios_auth_status = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.ios_hint = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            boolean z3;
            outputSerializedData.writeInt32(-1093926184);
            boolean z4 = true;
            int flag = TLObject.setFlag(this.flags, 1, this.fresh);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 4, this.ambiguous);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 256, this.permission_prompted);
            this.flags = flag3;
            if (this.slots != null) {
                z = true;
            } else {
                z = false;
            }
            int flag4 = TLObject.setFlag(flag3, 8, z);
            this.flags = flag4;
            if (this.env != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag5 = TLObject.setFlag(flag4, 32, z2);
            this.flags = flag5;
            if (this.ios_auth_status != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag6 = TLObject.setFlag(flag5, 64, z3);
            this.flags = flag6;
            if (this.ios_hint == null) {
                z4 = false;
            }
            int flag7 = TLObject.setFlag(flag6, 128, z4);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            this.status.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.trigger);
            outputSerializedData.writeInt64(this.seq);
            outputSerializedData.writeInt32(this.check_date);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.matched_subscription_id);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.slots);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.active_subscription_count);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.env.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                outputSerializedData.writeString(this.ios_auth_status);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeString(this.ios_hint);
            }
        }
    }

    public static class passwordInputSettings extends TLObject {
        public static final int constructor = -1036572727;
        public String email;
        public int flags;
        public String hint;
        public n6c new_algo;
        public byte[] new_password_hash;
        public g8c new_secure_settings;

        public static passwordInputSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            passwordInputSettings passwordinputsettings;
            if (-1036572727 != i) {
                passwordinputsettings = null;
            } else {
                passwordinputsettings = new passwordInputSettings();
            }
            return (passwordInputSettings) TLObject.TLdeserialize(passwordInputSettings.class, passwordinputsettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            TLObject tLObject;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.new_algo = n6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.new_password_hash = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.hint = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.email = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                int readInt322 = inputSerializedData.readInt32(z);
                if (354925740 != readInt322) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                this.new_secure_settings = (g8c) TLObject.TLdeserialize("secureSecretSettings", tLObject, inputSerializedData, readInt322, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1036572727);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.new_algo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeByteArray(this.new_password_hash);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.hint);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.email);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.new_secure_settings.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class passwordSettings extends TLObject {
        public static final int constructor = -1705233435;
        public String email;
        public int flags;
        public g8c secure_settings;

        public static passwordSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            passwordSettings passwordsettings;
            if (-1705233435 != i) {
                passwordsettings = null;
            } else {
                passwordsettings = new passwordSettings();
            }
            return (passwordSettings) TLObject.TLdeserialize(passwordSettings.class, passwordsettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            TLObject tLObject;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.email = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                int readInt322 = inputSerializedData.readInt32(z);
                if (354925740 != readInt322) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                this.secure_settings = (g8c) TLObject.TLdeserialize("secureSecretSettings", tLObject, inputSerializedData, readInt322, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1705233435);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.email);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.secure_settings.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class privacyRules extends TLObject {
        public static final int constructor = 1352683077;
        public ArrayList<TLRPC.PrivacyRule> rules = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static privacyRules TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            privacyRules privacyrules;
            if (1352683077 != i) {
                privacyrules = null;
            } else {
                privacyrules = new privacyRules();
            }
            return (privacyRules) TLObject.TLdeserialize(privacyRules.class, privacyrules, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.rules = Vector.deserialize(inputSerializedData, new cld((byte) 18), z);
            this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
            this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1352683077);
            Vector.serialize(outputSerializedData, this.rules);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class requirementToContactEmpty extends RequirementToContact {
        public static final int constructor = 84580409;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(84580409);
        }
    }

    public static class requirementToContactPaidMessages extends RequirementToContact {
        public static final int constructor = -1258914157;
        public long stars_amount;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.stars_amount = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1258914157);
            outputSerializedData.writeInt64(this.stars_amount);
        }
    }

    public static class requirementToContactPremium extends RequirementToContact {
        public static final int constructor = -444472087;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-444472087);
        }
    }

    public static class resolvedBusinessChatLinks extends TLObject {
        public static final int constructor = -1708937439;
        public int flags;
        public String message;
        public TLRPC.Peer peer;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static resolvedBusinessChatLinks TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            resolvedBusinessChatLinks resolvedbusinesschatlinks;
            if (-1708937439 != i) {
                resolvedbusinesschatlinks = null;
            } else {
                resolvedbusinesschatlinks = new resolvedBusinessChatLinks();
            }
            return (resolvedBusinessChatLinks) TLObject.TLdeserialize(resolvedBusinessChatLinks.class, resolvedbusinesschatlinks, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.message = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.entities = Vector.deserialize(inputSerializedData, new gc7((byte) 28), z);
            }
            this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
            this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1708937439);
            outputSerializedData.writeInt32(this.flags);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class simBindState extends TLObject {
        public static final int constructor = 102119109;
        public boolean bound;
        public int flags;
        public long last_seq;
        public boolean limited;
        public int next_check;
        public boolean primary;
        public v8c prompt;
        public boolean required;
        public boolean restricted;
        public int until_date;
        public boolean weak;

        public static simBindState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            simBindState simbindstate;
            if (102119109 != i) {
                simbindstate = null;
            } else {
                simbindstate = new simBindState();
            }
            return (simBindState) TLObject.TLdeserialize(simBindState.class, simbindstate, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            v8c v8cVar;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bound = TLObject.hasFlag(readInt32, 1);
            this.primary = TLObject.hasFlag(this.flags, 2);
            this.weak = TLObject.hasFlag(this.flags, 4);
            this.required = TLObject.hasFlag(this.flags, 16);
            this.restricted = TLObject.hasFlag(this.flags, 32);
            this.limited = TLObject.hasFlag(this.flags, 64);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                int readInt322 = inputSerializedData.readInt32(z);
                if (readInt322 != -583290743) {
                    if (readInt322 != 585150448) {
                        if (readInt322 != 1815256967) {
                            v8cVar = null;
                        } else {
                            v8cVar = v8c.simBindPromptBind;
                        }
                    } else {
                        v8cVar = v8c.simBindPromptPermission;
                    }
                } else {
                    v8cVar = v8c.simBindPromptWarning;
                }
                if (v8cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "SimBindPrompt", readInt322, z);
                }
                this.prompt = v8cVar;
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.next_check = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.last_seq = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(102119109);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.bound);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.primary);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.weak);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 16, this.required);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 32, this.restricted);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 64, this.limited);
            this.flags = flag6;
            if (this.prompt == null) {
                z = false;
            }
            int flag7 = TLObject.setFlag(flag6, 128, z);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.until_date);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.prompt.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.next_check);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt64(this.last_seq);
            }
        }
    }

    public static class webPagePreview extends TLObject {
        public static final int constructor = -1936029524;
        public TLRPC.MessageMedia media;
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static webPagePreview TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            webPagePreview webpagepreview;
            if (-1936029524 != i) {
                webpagepreview = null;
            } else {
                webpagepreview = new webPagePreview();
            }
            return (webPagePreview) TLObject.TLdeserialize(webPagePreview.class, webpagepreview, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
            this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1936029524);
            this.media.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class TL_webBrowserSettingsNotModified extends WebBrowserSettings {
        public static final int constructor = -1021538482;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1021538482);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }
}
