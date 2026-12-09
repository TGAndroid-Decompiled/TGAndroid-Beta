package org.telegram.tgnet.tl;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_account {

    public static class BusinessAwayMessageSchedule extends TLObject {
        public static BusinessAwayMessageSchedule TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_businessAwayMessageScheduleOutsideWorkHours;
            if (i != -1007487743) {
                if (i != -910564679) {
                    if (i != -867328308) {
                        tL_businessAwayMessageScheduleOutsideWorkHours = null;
                    } else {
                        tL_businessAwayMessageScheduleOutsideWorkHours = new TL_businessAwayMessageScheduleCustom();
                    }
                } else {
                    tL_businessAwayMessageScheduleOutsideWorkHours = new TL_businessAwayMessageScheduleAlways();
                }
            } else {
                tL_businessAwayMessageScheduleOutsideWorkHours = new TL_businessAwayMessageScheduleOutsideWorkHours();
            }
            return (BusinessAwayMessageSchedule) TLObject.TLdeserialize(BusinessAwayMessageSchedule.class, tL_businessAwayMessageScheduleOutsideWorkHours, inputSerializedData, i, z);
        }
    }

    public static abstract class ChatThemes extends TLObject {
        public static ChatThemes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (ChatThemes) TLObject.TLdeserialize(ChatThemes.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static ChatThemes fromConstructor(int i) {
            if (i != -1106673293) {
                if (i != -535699004) {
                    return null;
                }
                return new TL_chatThemesNotModified();
            }
            return new Tl_chatThemes();
        }
    }

    public static class EmailVerified extends TLObject {
        public static EmailVerified TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_emailVerifiedLogin;
            if (i != -507835039) {
                if (i != 731303195) {
                    tL_emailVerifiedLogin = null;
                } else {
                    tL_emailVerifiedLogin = new TL_emailVerified();
                }
            } else {
                tL_emailVerifiedLogin = new TL_emailVerifiedLogin();
            }
            return (EmailVerified) TLObject.TLdeserialize(EmailVerified.class, tL_emailVerifiedLogin, inputSerializedData, i, z);
        }
    }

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

    public static class Passkey extends TLObject {
        public static final int constructor = -1738457409;
        public int date;
        public int flags;
        public String id;
        public int last_usage_date;
        public String name;
        public long software_emoji_id;

        public static Passkey TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            Passkey passkey;
            if (i != -1738457409) {
                passkey = null;
            } else {
                passkey = new Passkey();
            }
            return (Passkey) TLObject.TLdeserialize(Passkey.class, passkey, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readString(z);
            this.name = inputSerializedData.readString(z);
            this.date = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.software_emoji_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.last_usage_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1738457409);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeString(this.name);
            outputSerializedData.writeInt32(this.date);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.software_emoji_id);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.last_usage_date);
            }
        }
    }

    public static class Passkeys extends TLObject {
        public static final int constructor = -119494116;
        public ArrayList<Passkey> passkeys = new ArrayList<>();

        public static Passkeys TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            Passkeys passkeys;
            if (i != -119494116) {
                passkeys = null;
            } else {
                passkeys = new Passkeys();
            }
            return (Passkeys) TLObject.TLdeserialize(Passkeys.class, passkeys, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.passkeys = Vector.deserialize(inputSerializedData, new ypb((byte) 14), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-119494116);
            Vector.serialize(outputSerializedData, this.passkeys);
        }
    }

    public static class Password extends TLObject {
        public TLRPC.PasswordKdfAlgo current_algo;
        public String email_unconfirmed_pattern;
        public int flags;
        public boolean has_password;
        public boolean has_recovery;
        public boolean has_secure_values;
        public String hint;
        public String login_email_pattern;
        public TLRPC.PasswordKdfAlgo new_algo;
        public TLRPC.SecurePasswordKdfAlgo new_secure_algo;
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

    public static class ReactionNotificationsFrom extends TLObject {
        public static ReactionNotificationsFrom TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_reactionNotificationsFromContacts;
            if (i != -1161583078) {
                if (i != 1268654752) {
                    tL_reactionNotificationsFromContacts = null;
                } else {
                    tL_reactionNotificationsFromContacts = new TL_reactionNotificationsFromAll();
                }
            } else {
                tL_reactionNotificationsFromContacts = new TL_reactionNotificationsFromContacts();
            }
            return (ReactionNotificationsFrom) TLObject.TLdeserialize(ReactionNotificationsFrom.class, tL_reactionNotificationsFromContacts, inputSerializedData, i, z);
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

    public static class ResetPasswordResult extends TLObject {
        public static ResetPasswordResult TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject resetpasswordfailedwait;
            if (i != -478701471) {
                if (i != -383330754) {
                    if (i != -370148227) {
                        resetpasswordfailedwait = null;
                    } else {
                        resetpasswordfailedwait = new resetPasswordRequestedWait();
                    }
                } else {
                    resetpasswordfailedwait = new resetPasswordOk();
                }
            } else {
                resetpasswordfailedwait = new resetPasswordFailedWait();
            }
            return (ResetPasswordResult) TLObject.TLdeserialize(ResetPasswordResult.class, resetpasswordfailedwait, inputSerializedData, i, z);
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

    public static class SavedRingtone extends TLObject {
        public static SavedRingtone TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_savedRingtone;
            if (i != -1222230163) {
                if (i != 523271863) {
                    tL_savedRingtone = null;
                } else {
                    tL_savedRingtone = new TL_savedRingtoneConverted();
                }
            } else {
                tL_savedRingtone = new TL_savedRingtone();
            }
            return (SavedRingtone) TLObject.TLdeserialize(SavedRingtone.class, tL_savedRingtone, inputSerializedData, i, z);
        }
    }

    public static class SavedRingtones extends TLObject {
        public static SavedRingtones TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_savedRingtones;
            if (i != -1041683259) {
                if (i != -67704655) {
                    tL_savedRingtones = null;
                } else {
                    tL_savedRingtones = new TL_savedRingtonesNotModified();
                }
            } else {
                tL_savedRingtones = new TL_savedRingtones();
            }
            return (SavedRingtones) TLObject.TLdeserialize(SavedRingtones.class, tL_savedRingtones, inputSerializedData, i, z);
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

    public static class TL_businessAwayMessage extends TLObject {
        public static final int constructor = -283809188;
        public int flags;
        public boolean offline_only;
        public TL_businessRecipients recipients;
        public BusinessAwayMessageSchedule schedule;
        public int shortcut_id;

        public static TL_businessAwayMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessAwayMessage tL_businessAwayMessage;
            if (i != -283809188) {
                tL_businessAwayMessage = null;
            } else {
                tL_businessAwayMessage = new TL_businessAwayMessage();
            }
            return (TL_businessAwayMessage) TLObject.TLdeserialize(TL_businessAwayMessage.class, tL_businessAwayMessage, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.offline_only = TLObject.hasFlag(readInt32, 1);
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.schedule = BusinessAwayMessageSchedule.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.recipients = TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-283809188);
            int flag = TLObject.setFlag(this.flags, 1, this.offline_only);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.schedule.serializeToStream(outputSerializedData);
            this.recipients.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_businessAwayMessageScheduleAlways extends BusinessAwayMessageSchedule {
        public static final int constructor = -910564679;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-910564679);
        }
    }

    public static class TL_businessAwayMessageScheduleCustom extends BusinessAwayMessageSchedule {
        public static final int constructor = -867328308;
        public int end_date;
        public int start_date;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.start_date = inputSerializedData.readInt32(z);
            this.end_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-867328308);
            outputSerializedData.writeInt32(this.start_date);
            outputSerializedData.writeInt32(this.end_date);
        }
    }

    public static class TL_businessAwayMessageScheduleOutsideWorkHours extends BusinessAwayMessageSchedule {
        public static final int constructor = -1007487743;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1007487743);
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
                this.entities = Vector.deserialize(inputSerializedData, new w47((byte) 23), z);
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

    public static class TL_businessGreetingMessage extends TLObject {
        public static final int constructor = -451302485;
        public int no_activity_days;
        public TL_businessRecipients recipients;
        public int shortcut_id;

        public static TL_businessGreetingMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessGreetingMessage tL_businessGreetingMessage;
            if (i != -451302485) {
                tL_businessGreetingMessage = null;
            } else {
                tL_businessGreetingMessage = new TL_businessGreetingMessage();
            }
            return (TL_businessGreetingMessage) TLObject.TLdeserialize(TL_businessGreetingMessage.class, tL_businessGreetingMessage, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.recipients = TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.no_activity_days = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-451302485);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.recipients.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.no_activity_days);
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

    public static class TL_businessWeeklyOpen extends TLObject {
        public static final int constructor = 302717625;
        public int end_minute;
        public int start_minute;

        public static TL_businessWeeklyOpen TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessWeeklyOpen tL_businessWeeklyOpen;
            if (i != 302717625) {
                tL_businessWeeklyOpen = null;
            } else {
                tL_businessWeeklyOpen = new TL_businessWeeklyOpen();
            }
            return (TL_businessWeeklyOpen) TLObject.TLdeserialize(TL_businessWeeklyOpen.class, tL_businessWeeklyOpen, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.start_minute = inputSerializedData.readInt32(z);
            this.end_minute = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(302717625);
            outputSerializedData.writeInt32(this.start_minute);
            outputSerializedData.writeInt32(this.end_minute);
        }
    }

    public static class TL_businessWorkHours extends TLObject {
        public static final int constructor = -1936543592;
        public int flags;
        public boolean open_now;
        public String timezone_id;
        public ArrayList<TL_businessWeeklyOpen> weekly_open = new ArrayList<>();

        public static TL_businessWorkHours TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_businessWorkHours tL_businessWorkHours;
            if (i != -1936543592) {
                tL_businessWorkHours = null;
            } else {
                tL_businessWorkHours = new TL_businessWorkHours();
            }
            return (TL_businessWorkHours) TLObject.TLdeserialize(TL_businessWorkHours.class, tL_businessWorkHours, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.open_now = TLObject.hasFlag(readInt32, 1);
            this.timezone_id = inputSerializedData.readString(z);
            this.weekly_open = Vector.deserialize(inputSerializedData, new ypb((byte) 15), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1936543592);
            int flag = TLObject.setFlag(this.flags, 1, this.open_now);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.timezone_id);
            Vector.serialize(outputSerializedData, this.weekly_open);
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

    public static class TL_contactBirthday extends TLObject {
        public static final int constructor = 496600883;
        public TL_birthday birthday;
        public long contact_id;

        public static TL_contactBirthday TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_contactBirthday tL_contactBirthday;
            if (i != 496600883) {
                tL_contactBirthday = null;
            } else {
                tL_contactBirthday = new TL_contactBirthday();
            }
            return (TL_contactBirthday) TLObject.TLdeserialize(TL_contactBirthday.class, tL_contactBirthday, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.contact_id = inputSerializedData.readInt64(z);
            this.birthday = TL_birthday.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(496600883);
            outputSerializedData.writeInt64(this.contact_id);
            this.birthday.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_emailVerified extends EmailVerified {
        public static final int constructor = 731303195;
        public String email;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.email = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(731303195);
            outputSerializedData.writeString(this.email);
        }
    }

    public static class TL_emailVerifiedLogin extends EmailVerified {
        public static final int constructor = -507835039;
        public String email;
        public TLRPC.auth_SentCode sent_code;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.email = inputSerializedData.readString(z);
            this.sent_code = TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-507835039);
            outputSerializedData.writeString(this.email);
            this.sent_code.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_emojiStatuses extends EmojiStatuses {
        public static final int constructor = -1866176559;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.statuses = Vector.deserialize(inputSerializedData, new ypb((byte) 16), z);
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
        public BusinessAwayMessageSchedule schedule;
        public int shortcut_id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.offline_only = TLObject.hasFlag(readInt32, 1);
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.schedule = BusinessAwayMessageSchedule.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.users = Vector.deserialize(inputSerializedData, new vpb((byte) 4), z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.exclude_users = Vector.deserialize(inputSerializedData, new vpb((byte) 4), z);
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
                this.entities = Vector.deserialize(inputSerializedData, new w47((byte) 23), z);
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

    public static class TL_inputBusinessGreetingMessage extends TLObject {
        public static final int constructor = 26528571;
        public int no_activity_days;
        public TL_inputBusinessRecipients recipients;
        public int shortcut_id;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.shortcut_id = inputSerializedData.readInt32(z);
            this.recipients = TL_inputBusinessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.no_activity_days = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(26528571);
            outputSerializedData.writeInt32(this.shortcut_id);
            this.recipients.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.no_activity_days);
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
                this.users = Vector.deserialize(inputSerializedData, new vpb((byte) 4), z);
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
                this.current_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
            this.new_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_secure_algo = TLRPC.SecurePasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.current_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
            this.new_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_secure_algo = TLRPC.SecurePasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
        public ReactionNotificationsFrom messages_notify_from;
        public ReactionNotificationsFrom poll_votes_notify_from;
        public boolean show_previews;
        public TLRPC.NotificationSound sound;
        public ReactionNotificationsFrom stories_notify_from;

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
                this.messages_notify_from = ReactionNotificationsFrom.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.stories_notify_from = ReactionNotificationsFrom.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.poll_votes_notify_from = ReactionNotificationsFrom.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.sound = TLRPC.NotificationSound.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    public static class TL_savedRingtone extends SavedRingtone {
        public static final int constructor = -1222230163;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1222230163);
        }
    }

    public static class TL_savedRingtoneConverted extends SavedRingtone {
        public static final int constructor = 523271863;
        public TLRPC.Document document;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(523271863);
            this.document.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_savedRingtones extends SavedRingtones {
        public static final int constructor = -1041683259;
        public long hash;
        public ArrayList<TLRPC.Document> ringtones = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.ringtones = Vector.deserialize(inputSerializedData, new spb((byte) 28), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1041683259);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.ringtones);
        }
    }

    public static class TL_savedRingtonesNotModified extends SavedRingtones {
        public static final int constructor = -67704655;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-67704655);
        }
    }

    public static class TL_themes extends Themes {
        public static final int constructor = -1707242387;
        public long hash;
        public ArrayList<TLRPC.TL_theme> themes = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.themes = Vector.deserialize(inputSerializedData, new ypb((byte) 17), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1707242387);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.themes);
        }
    }

    public static class TL_themesNotModified extends Themes {
        public static final int constructor = -199313886;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-199313886);
        }
    }

    public static class TL_wallPapers extends WallPapers {
        public static final int constructor = -842824308;
        public long hash;
        public ArrayList<TLRPC.WallPaper> wallpapers = new ArrayList<>();

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.hash = inputSerializedData.readInt64(z);
            this.wallpapers = Vector.deserialize(inputSerializedData, new ypb((byte) 18), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-842824308);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.wallpapers);
        }
    }

    public static class TL_wallPapersNotModified extends WallPapers {
        public static final int constructor = 471437699;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(471437699);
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
            this.external_exceptions = Vector.deserialize(inputSerializedData, new ypb((byte) 19), z);
            this.inapp_exceptions = Vector.deserialize(inputSerializedData, new ypb((byte) 19), z);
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

    public static class Themes extends TLObject {
        public static Themes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_themes;
            if (i != -1707242387) {
                if (i != -199313886) {
                    tL_themes = null;
                } else {
                    tL_themes = new TL_themesNotModified();
                }
            } else {
                tL_themes = new TL_themes();
            }
            return (Themes) TLObject.TLdeserialize(Themes.class, tL_themes, inputSerializedData, i, z);
        }
    }

    public static class Tl_chatThemes extends ChatThemes {
        public static final int constructor = -1106673293;
        public ArrayList<TLRPC.Chat> chats;
        public int flags;
        public long hash;
        public String next_offset;
        public ArrayList<TLRPC.ChatTheme> themes;
        public ArrayList<TLRPC.User> users;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.hash = inputSerializedData.readInt64(z);
            this.themes = Vector.deserialize(inputSerializedData, new ypb((byte) 20), z);
            this.chats = Vector.deserialize(inputSerializedData, new spb((byte) 3), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.next_offset = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1106673293);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.hash);
            Vector.serialize(outputSerializedData, this.themes);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.next_offset);
            }
        }
    }

    public static class WallPapers extends TLObject {
        public static WallPapers TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_wallPapers;
            if (i != -842824308) {
                if (i != 471437699) {
                    tL_wallPapers = null;
                } else {
                    tL_wallPapers = new TL_wallPapersNotModified();
                }
            } else {
                tL_wallPapers = new TL_wallPapers();
            }
            return (WallPapers) TLObject.TLdeserialize(WallPapers.class, tL_wallPapers, inputSerializedData, i, z);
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

    public static class acceptAuthorization extends TLObject {
        public static final int constructor = -202552205;
        public long bot_id;
        public TLRPC.TL_secureCredentialsEncrypted credentials;
        public String public_key;
        public String scope;
        public ArrayList<TLRPC.TL_secureValueHash> value_hashes = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-202552205);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeString(this.scope);
            outputSerializedData.writeString(this.public_key);
            Vector.serialize(outputSerializedData, this.value_hashes);
            this.credentials.serializeToStream(outputSerializedData);
        }
    }

    public static class authorizationForm extends TLObject {
        public static final int constructor = -1389486888;
        public int flags;
        public String privacy_policy_url;
        public ArrayList<TLRPC.SecureRequiredType> required_types = new ArrayList<>();
        public ArrayList<TLRPC.TL_secureValue> values = new ArrayList<>();
        public ArrayList<TLRPC.SecureValueError> errors = new ArrayList<>();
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
            this.required_types = Vector.deserialize(inputSerializedData, new ypb((byte) 4), z);
            this.values = Vector.deserialize(inputSerializedData, new ypb((byte) 21), z);
            this.errors = Vector.deserialize(inputSerializedData, new ypb((byte) 22), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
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
            this.authorizations = Vector.deserialize(inputSerializedData, new ypb((byte) 23), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1275039392);
            outputSerializedData.writeInt32(this.authorization_ttl_days);
            Vector.serialize(outputSerializedData, this.authorizations);
        }
    }

    public static class autoDownloadSettings extends TLObject {
        public static final int constructor = 1674235686;
        public TLRPC.TL_autoDownloadSettings high;
        public TLRPC.TL_autoDownloadSettings low;
        public TLRPC.TL_autoDownloadSettings medium;

        public static autoDownloadSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            autoDownloadSettings autodownloadsettings;
            if (1674235686 != i) {
                autodownloadsettings = null;
            } else {
                autodownloadsettings = new autoDownloadSettings();
            }
            return (autoDownloadSettings) TLObject.TLdeserialize(autoDownloadSettings.class, autodownloadsettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.low = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.medium = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.high = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1674235686);
            this.low.serializeToStream(outputSerializedData);
            this.medium.serializeToStream(outputSerializedData);
            this.high.serializeToStream(outputSerializedData);
        }
    }

    public static class businessChatLinks extends TLObject {
        public static final int constructor = -331111727;
        public ArrayList<TL_businessChatLink> links = new ArrayList<>();
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static businessChatLinks TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            businessChatLinks businesschatlinks;
            if (-331111727 != i) {
                businesschatlinks = null;
            } else {
                businesschatlinks = new businessChatLinks();
            }
            return (businessChatLinks) TLObject.TLdeserialize(businessChatLinks.class, businesschatlinks, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.links = Vector.deserialize(inputSerializedData, new ypb((byte) 24), z);
            this.chats = Vector.deserialize(inputSerializedData, new spb((byte) 3), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-331111727);
            Vector.serialize(outputSerializedData, this.links);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class cancelPasswordEmail extends TLObject {
        public static final int constructor = -1043606090;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1043606090);
        }
    }

    public static class changeAuthorizationSettings extends TLObject {
        public static final int constructor = 1089766498;
        public boolean call_requests_disabled;
        public boolean confirmed;
        public boolean encrypted_requests_disabled;
        public int flags;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1089766498);
            int flag = TLObject.setFlag(this.flags, 8, this.confirmed);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.hash);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeBool(this.encrypted_requests_disabled);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeBool(this.call_requests_disabled);
            }
        }
    }

    public static class changePhone extends TLObject {
        public static final int constructor = 1891839707;
        public String phone_code;
        public String phone_code_hash;
        public String phone_number;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1891839707);
            outputSerializedData.writeString(this.phone_number);
            outputSerializedData.writeString(this.phone_code_hash);
            outputSerializedData.writeString(this.phone_code);
        }
    }

    public static class checkUsername extends TLObject {
        public static final int constructor = 655677548;
        public String username;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(655677548);
            outputSerializedData.writeString(this.username);
        }
    }

    public static class clearRecentEmojiStatuses extends TLObject {
        public static final int constructor = 404757166;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(404757166);
        }
    }

    public static class confirmPasswordEmail extends TLObject {
        public static final int constructor = -1881204448;
        public String code;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1881204448);
            outputSerializedData.writeString(this.code);
        }
    }

    public static class confirmPhone extends TLObject {
        public static final int constructor = 1596029123;
        public String phone_code;
        public String phone_code_hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1596029123);
            outputSerializedData.writeString(this.phone_code_hash);
            outputSerializedData.writeString(this.phone_code);
        }
    }

    public static class connectedBots extends TLObject {
        public static final int constructor = 400029819;
        public ArrayList<TL_connectedBot> connected_bots = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static connectedBots TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            connectedBots connectedbots;
            if (i != 400029819) {
                connectedbots = null;
            } else {
                connectedbots = new connectedBots();
            }
            return (connectedBots) TLObject.TLdeserialize(connectedBots.class, connectedbots, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.connected_bots = Vector.deserialize(inputSerializedData, new ypb((byte) 25), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(400029819);
            Vector.serialize(outputSerializedData, this.connected_bots);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class contactBirthdays extends TLObject {
        public static final int constructor = 290452237;
        public ArrayList<TL_contactBirthday> contacts = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static contactBirthdays TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            contactBirthdays contactbirthdays;
            if (i != 290452237) {
                contactbirthdays = null;
            } else {
                contactbirthdays = new contactBirthdays();
            }
            return (contactBirthdays) TLObject.TLdeserialize(contactBirthdays.class, contactbirthdays, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.contacts = Vector.deserialize(inputSerializedData, new ypb((byte) 26), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(290452237);
            Vector.serialize(outputSerializedData, this.contacts);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class contentSettings extends TLObject {
        public static final int constructor = 1474462241;
        public int flags;
        public boolean sensitive_can_change;
        public boolean sensitive_enabled;

        public static contentSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            contentSettings contentsettings;
            if (1474462241 != i) {
                contentsettings = null;
            } else {
                contentsettings = new contentSettings();
            }
            return (contentSettings) TLObject.TLdeserialize(contentSettings.class, contentsettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.sensitive_enabled = TLObject.hasFlag(readInt32, 1);
            this.sensitive_can_change = TLObject.hasFlag(this.flags, 2);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1474462241);
            int flag = TLObject.setFlag(this.flags, 1, this.sensitive_enabled);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sensitive_can_change);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    public static class createBusinessChatLink extends TLObject {
        public static final int constructor = -2007898482;
        public TL_inputBusinessChatLink link;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2007898482);
            this.link.serializeToStream(outputSerializedData);
        }
    }

    public static class createTheme extends TLObject {
        public static final int constructor = -2077048289;
        public TLRPC.InputDocument document;
        public int flags;
        public TLRPC.TL_inputThemeSettings settings;
        public String slug;
        public String title;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2077048289);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeString(this.title);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.settings.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class declinePasswordReset extends TLObject {
        public static final int constructor = 1284770294;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1284770294);
        }
    }

    public static class deleteAccount extends TLObject {
        public static final int constructor = 1099779595;
        public String reason;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1099779595);
            outputSerializedData.writeString(this.reason);
        }
    }

    public static class deleteBusinessChatLink extends TLObject {
        public static final int constructor = 1611085428;
        public String slug;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1611085428);
            outputSerializedData.writeString(this.slug);
        }
    }

    public static class deleteSecureValue extends TLObject {
        public static final int constructor = -1199522741;
        public ArrayList<TLRPC.SecureValueType> types = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1199522741);
            Vector.serialize(outputSerializedData, this.types);
        }
    }

    public static class disablePeerConnectedBot extends TLObject {
        public static final int constructor = 1581481689;
        public TLRPC.InputPeer peer;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1581481689);
            this.peer.serializeToStream(outputSerializedData);
        }
    }

    public static class editBusinessChatLink extends TLObject {
        public static final int constructor = -1942744913;
        public TL_inputBusinessChatLink link;
        public String slug;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1942744913);
            outputSerializedData.writeString(this.slug);
            this.link.serializeToStream(outputSerializedData);
        }
    }

    public static class getAccountTTL extends TLObject {
        public static final int constructor = 150761757;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_accountDaysTTL.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(150761757);
        }
    }

    public static class getAllSecureValues extends TLObject {
        public static final int constructor = -1299661699;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return Vector.TLDeserialize(inputSerializedData, i, z, new ypb((byte) 21));
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1299661699);
        }
    }

    public static class getAuthorizationForm extends TLObject {
        public static final int constructor = -1456907910;
        public long bot_id;
        public String public_key;
        public String scope;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return authorizationForm.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1456907910);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeString(this.scope);
            outputSerializedData.writeString(this.public_key);
        }
    }

    public static class getAuthorizations extends TLObject {
        public static final int constructor = -484392616;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return authorizations.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-484392616);
        }
    }

    public static class getAutoDownloadSettings extends TLObject {
        public static final int constructor = 1457130303;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return autoDownloadSettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1457130303);
        }
    }

    public static class getBirthdays extends TLObject {
        public static final int constructor = -621959068;
        public TL_birthday birthday;
        public int flags;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return contactBirthdays.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-621959068);
        }
    }

    public static class getBusinessChatLinks extends TLObject {
        public static final int constructor = 1869667809;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return businessChatLinks.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1869667809);
        }
    }

    public static class getChannelDefaultEmojiStatuses extends TLObject {
        public static final int constructor = 1999087573;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return EmojiStatuses.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1999087573);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getChannelRestrictedStatusEmojis extends TLObject {
        public static final int constructor = 900325589;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.EmojiList.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(900325589);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getConnectedBots extends TLObject {
        public static final int constructor = 1319421967;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return connectedBots.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1319421967);
        }
    }

    public static class getContactSignUpNotification extends TLObject {
        public static final int constructor = -1626880216;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1626880216);
        }
    }

    public static class getContentSettings extends TLObject {
        public static final int constructor = -1952756306;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return contentSettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1952756306);
        }
    }

    public static class getDefaultBackgroundEmojis extends TLObject {
        public static final int constructor = -1509246514;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.EmojiList.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1509246514);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getDefaultEmojiStatuses extends TLObject {
        public static final int constructor = -696962170;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return EmojiStatuses.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-696962170);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getDefaultGroupPhotoEmojis extends TLObject {
        public static final int constructor = -1856479058;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.EmojiList.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1856479058);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getDefaultProfilePhotoEmojis extends TLObject {
        public static final int constructor = -495647960;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.EmojiList.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-495647960);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getGlobalPrivacySettings extends TLObject {
        public static final int constructor = -349483786;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.GlobalPrivacySettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-349483786);
        }
    }

    public static class getMultiWallPapers extends TLObject {
        public static final int constructor = 1705865692;
        public ArrayList<TLRPC.InputWallPaper> wallpapers = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return Vector.TLDeserialize(inputSerializedData, i, z, new ypb((byte) 18));
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1705865692);
            Vector.serialize(outputSerializedData, this.wallpapers);
        }
    }

    public static class getNotifyExceptions extends TLObject {
        public static final int constructor = 1398240377;
        public boolean compare_sound;
        public int flags;
        public TLRPC.InputNotifyPeer peer;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1398240377);
            int flag = TLObject.setFlag(this.flags, 2, this.compare_sound);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.peer.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class getNotifySettings extends TLObject {
        public static final int constructor = 313765169;
        public TLRPC.InputNotifyPeer peer;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.PeerNotifySettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(313765169);
            this.peer.serializeToStream(outputSerializedData);
        }
    }

    public static class getPaidMessagesRevenue extends TLObject {
        public static final int constructor = 431639143;
        public int flags;
        public TLRPC.InputPeer parent_peer;
        public TLRPC.InputUser user_id;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return paidMessagesRevenue.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(431639143);
            int i = this.flags;
            if (this.parent_peer != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.parent_peer.serializeToStream(outputSerializedData);
            }
            this.user_id.serializeToStream(outputSerializedData);
        }
    }

    public static class getPasswordSettings extends TLObject {
        public static final int constructor = -1663767815;
        public TLRPC.InputCheckPasswordSRP password;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return passwordSettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1663767815);
            this.password.serializeToStream(outputSerializedData);
        }
    }

    public static class getPrivacy extends TLObject {
        public static final int constructor = -623130288;
        public TLRPC.InputPrivacyKey key;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return privacyRules.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-623130288);
            this.key.serializeToStream(outputSerializedData);
        }
    }

    public static class getReactionsNotifySettings extends TLObject {
        public static final int constructor = 115172684;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TL_reactionsNotifySettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(115172684);
        }
    }

    public static class getRecentEmojiStatuses extends TLObject {
        public static final int constructor = 257392901;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return EmojiStatuses.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(257392901);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getRequirementsToContact extends TLObject {
        public static final int constructor = -660962397;
        public ArrayList<TLRPC.InputUser> id = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return Vector.TLDeserialize(inputSerializedData, i, z, new ypb((byte) 27));
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = Vector.deserialize(inputSerializedData, new vpb((byte) 4), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-660962397);
            Vector.serialize(outputSerializedData, this.id);
        }
    }

    public static class getSavedMusicByID extends TLObject {
        public static final int constructor = 1970513129;
        public ArrayList<TLRPC.InputDocument> documents = new ArrayList<>();
        public TLRPC.InputUser id;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.SavedMusic.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1970513129);
            this.id.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.documents);
        }
    }

    public static class getSavedMusicIds extends TLObject {
        public static final int constructor = -526557265;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return SavedMusicIds.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-526557265);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getSavedRingtones extends TLObject {
        public static final int constructor = -510647672;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return SavedRingtones.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-510647672);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getSecureValue extends TLObject {
        public static final int constructor = 1936088002;
        public ArrayList<TLRPC.SecureValueType> types = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return Vector.TLDeserialize(inputSerializedData, i, z, new ypb((byte) 21));
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1936088002);
            Vector.serialize(outputSerializedData, this.types);
        }
    }

    public static class getTheme extends TLObject {
        public static final int constructor = -1919060949;
        public long document_id;
        public String format;
        public TLRPC.InputTheme theme;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1919060949);
            outputSerializedData.writeString(this.format);
            this.theme.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.document_id);
        }
    }

    public static class getThemes extends TLObject {
        public static final int constructor = 1913054296;
        public String format;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return Themes.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1913054296);
            outputSerializedData.writeString(this.format);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getTmpPassword extends TLObject {
        public static final int constructor = 1151208273;
        public TLRPC.InputCheckPasswordSRP password;
        public int period;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return tmpPassword.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1151208273);
            this.password.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.period);
        }
    }

    public static class getWallPaper extends TLObject {
        public static final int constructor = -57811990;
        public TLRPC.InputWallPaper wallpaper;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-57811990);
            this.wallpaper.serializeToStream(outputSerializedData);
        }
    }

    public static class getWallPapers extends TLObject {
        public static final int constructor = 127302966;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return WallPapers.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(127302966);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class getWebAuthorizations extends TLObject {
        public static final int constructor = 405695855;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return webAuthorizations.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(405695855);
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
        public TLRPC.TL_dataJSON client_data;
        public byte[] signature;
        public String user_handle;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.client_data = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
        public TLRPC.TL_dataJSON client_data;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.client_data = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.subscriptions = Vector.deserialize(inputSerializedData, new ypb((byte) 28), z);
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

    public static class installTheme extends TLObject {
        public static final int constructor = 2061776695;
        public boolean dark;
        public int flags;
        public String format;
        public TLRPC.InputTheme theme;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2061776695);
            int flag = TLObject.setFlag(this.flags, 1, this.dark);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.format);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.theme.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class installWallPaper extends TLObject {
        public static final int constructor = -18000023;
        public TLRPC.TL_wallPaperSettings settings;
        public TLRPC.InputWallPaper wallpaper;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-18000023);
            this.wallpaper.serializeToStream(outputSerializedData);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class paidMessagesRevenue extends TLObject {
        public static final int constructor = 504403720;
        public long stars_amount;

        public static paidMessagesRevenue TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            paidMessagesRevenue paidmessagesrevenue;
            if (i != 504403720) {
                paidmessagesrevenue = null;
            } else {
                paidmessagesrevenue = new paidMessagesRevenue();
            }
            return (paidMessagesRevenue) TLObject.TLdeserialize(paidMessagesRevenue.class, paidmessagesrevenue, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.stars_amount = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(504403720);
            outputSerializedData.writeInt64(this.stars_amount);
        }
    }

    public static class passkeyLoginOptions extends TLObject {
        public static final int constructor = -503089271;
        public TLRPC.TL_dataJSON options;

        public static passkeyLoginOptions TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            passkeyLoginOptions passkeyloginoptions;
            if (i != -503089271) {
                passkeyloginoptions = null;
            } else {
                passkeyloginoptions = new passkeyLoginOptions();
            }
            return (passkeyLoginOptions) TLObject.TLdeserialize(passkeyLoginOptions.class, passkeyloginoptions, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.options = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-503089271);
            this.options.serializeToStream(outputSerializedData);
        }
    }

    public static class passkeyRegistrationOptions extends TLObject {
        public static final int constructor = -513057567;
        public TLRPC.TL_dataJSON options;

        public static passkeyRegistrationOptions TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            passkeyRegistrationOptions passkeyregistrationoptions;
            if (i != -513057567) {
                passkeyregistrationoptions = null;
            } else {
                passkeyregistrationoptions = new passkeyRegistrationOptions();
            }
            return (passkeyRegistrationOptions) TLObject.TLdeserialize(passkeyRegistrationOptions.class, passkeyregistrationoptions, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.options = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-513057567);
            this.options.serializeToStream(outputSerializedData);
        }
    }

    public static class passwordInputSettings extends TLObject {
        public static final int constructor = -1036572727;
        public String email;
        public int flags;
        public String hint;
        public TLRPC.PasswordKdfAlgo new_algo;
        public byte[] new_password_hash;
        public TLRPC.TL_secureSecretSettings new_secure_settings;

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
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.new_algo = TLRPC.PasswordKdfAlgo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                this.new_secure_settings = TLRPC.TL_secureSecretSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
        public TLRPC.TL_secureSecretSettings secure_settings;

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
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.email = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.secure_settings = TLRPC.TL_secureSecretSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
            this.rules = Vector.deserialize(inputSerializedData, new ypb((byte) 29), z);
            this.chats = Vector.deserialize(inputSerializedData, new spb((byte) 3), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1352683077);
            Vector.serialize(outputSerializedData, this.rules);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class registerDevice extends TLObject {
        public static final int constructor = -326762118;
        public boolean app_sandbox;
        public int flags;
        public boolean no_muted;
        public ArrayList<Long> other_uids = new ArrayList<>();
        public byte[] secret;
        public String token;
        public int token_type;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-326762118);
            int flag = TLObject.setFlag(this.flags, 1, this.no_muted);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt32(this.token_type);
            outputSerializedData.writeString(this.token);
            outputSerializedData.writeBool(this.app_sandbox);
            outputSerializedData.writeByteArray(this.secret);
            Vector.serializeLong(outputSerializedData, this.other_uids);
        }
    }

    public static class reorderUsernames extends TLObject {
        public static final int constructor = -279966037;
        public ArrayList<String> order = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-279966037);
            Vector.serializeString(outputSerializedData, this.order);
        }
    }

    public static class reportPeer extends TLObject {
        public static final int constructor = -977650298;
        public String message;
        public TLRPC.InputPeer peer;
        public TLRPC.ReportReason reason;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-977650298);
            this.peer.serializeToStream(outputSerializedData);
            this.reason.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.message);
        }
    }

    public static class reportProfilePhoto extends TLObject {
        public static final int constructor = -91437323;
        public String message;
        public TLRPC.InputPeer peer;
        public TLRPC.InputPhoto photo_id;
        public TLRPC.ReportReason reason;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-91437323);
            this.peer.serializeToStream(outputSerializedData);
            this.photo_id.serializeToStream(outputSerializedData);
            this.reason.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.message);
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

    public static class resendPasswordEmail extends TLObject {
        public static final int constructor = 2055154197;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2055154197);
        }
    }

    public static class resetAuthorization extends TLObject {
        public static final int constructor = -545786948;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-545786948);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class resetNotifySettings extends TLObject {
        public static final int constructor = -612493497;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-612493497);
        }
    }

    public static class resetPassword extends TLObject {
        public static final int constructor = -1828139493;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return ResetPasswordResult.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1828139493);
        }
    }

    public static class resetPasswordFailedWait extends ResetPasswordResult {
        public static final int constructor = -478701471;
        public int retry_date;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.retry_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-478701471);
            outputSerializedData.writeInt32(this.retry_date);
        }
    }

    public static class resetPasswordOk extends ResetPasswordResult {
        public static final int constructor = -383330754;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-383330754);
        }
    }

    public static class resetPasswordRequestedWait extends ResetPasswordResult {
        public static final int constructor = -370148227;
        public int until_date;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.until_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-370148227);
            outputSerializedData.writeInt32(this.until_date);
        }
    }

    public static class resetWallPapers extends TLObject {
        public static final int constructor = -1153722364;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1153722364);
        }
    }

    public static class resetWebAuthorization extends TLObject {
        public static final int constructor = 755087855;
        public long hash;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(755087855);
            outputSerializedData.writeInt64(this.hash);
        }
    }

    public static class resetWebAuthorizations extends TLObject {
        public static final int constructor = 1747789204;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1747789204);
        }
    }

    public static class resolveBusinessChatLink extends TLObject {
        public static final int constructor = 1418913262;
        public String slug;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return resolvedBusinessChatLinks.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1418913262);
            outputSerializedData.writeString(this.slug);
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
                this.entities = Vector.deserialize(inputSerializedData, new w47((byte) 23), z);
            }
            this.chats = Vector.deserialize(inputSerializedData, new spb((byte) 3), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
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

    public static class saveAutoDownloadSettings extends TLObject {
        public static final int constructor = 1995661875;
        public int flags;
        public boolean high;
        public boolean low;
        public TLRPC.TL_autoDownloadSettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1995661875);
            int flag = TLObject.setFlag(this.flags, 1, this.low);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.high);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class saveRingtone extends TLObject {
        public static final int constructor = 1038768899;
        public TLRPC.InputDocument id;
        public boolean unsave;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return SavedRingtone.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1038768899);
            this.id.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.unsave);
        }
    }

    public static class saveSecureValue extends TLObject {
        public static final int constructor = -1986010339;
        public long secure_secret_id;
        public TLRPC.TL_inputSecureValue value;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_secureValue.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1986010339);
            this.value.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.secure_secret_id);
        }
    }

    public static class saveTheme extends TLObject {
        public static final int constructor = -229175188;
        public TLRPC.InputTheme theme;
        public boolean unsave;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-229175188);
            this.theme.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.unsave);
        }
    }

    public static class saveWallPaper extends TLObject {
        public static final int constructor = 1817860919;
        public TLRPC.TL_wallPaperSettings settings;
        public boolean unsave;
        public TLRPC.InputWallPaper wallpaper;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1817860919);
            this.wallpaper.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.unsave);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class sendChangePhoneCode extends TLObject {
        public static final int constructor = -2108208411;
        public String phone_number;
        public TLRPC.TL_codeSettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2108208411);
            outputSerializedData.writeString(this.phone_number);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class sendConfirmPhoneCode extends TLObject {
        public static final int constructor = 457157256;
        public String hash;
        public TLRPC.TL_codeSettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(457157256);
            outputSerializedData.writeString(this.hash);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class sendVerifyEmailCode extends TLObject {
        public static final int constructor = -1730136133;
        public String email;
        public TLRPC.EmailVerifyPurpose purpose;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return sentEmailCode.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1730136133);
            this.purpose.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.email);
        }
    }

    public static class sendVerifyPhoneCode extends TLObject {
        public static final int constructor = -1516022023;
        public String phone_number;
        public TLRPC.TL_codeSettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1516022023);
            outputSerializedData.writeString(this.phone_number);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class sentEmailCode extends TLObject {
        public static final int constructor = -2128640689;
        public String email_pattern;
        public int length;

        public static sentEmailCode TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            sentEmailCode sentemailcode;
            if (-2128640689 != i) {
                sentemailcode = null;
            } else {
                sentemailcode = new sentEmailCode();
            }
            return (sentEmailCode) TLObject.TLdeserialize(sentEmailCode.class, sentemailcode, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.email_pattern = inputSerializedData.readString(z);
            this.length = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2128640689);
            outputSerializedData.writeString(this.email_pattern);
            outputSerializedData.writeInt32(this.length);
        }
    }

    public static class setAccountTTL extends TLObject {
        public static final int constructor = 608323678;
        public TLRPC.TL_accountDaysTTL ttl;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(608323678);
            this.ttl.serializeToStream(outputSerializedData);
        }
    }

    public static class setAuthorizationTTL extends TLObject {
        public static final int constructor = -1081501024;
        public int authorization_ttl_days;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1081501024);
            outputSerializedData.writeInt32(this.authorization_ttl_days);
        }
    }

    public static class setContactSignUpNotification extends TLObject {
        public static final int constructor = -806076575;
        public boolean silent;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-806076575);
            outputSerializedData.writeBool(this.silent);
        }
    }

    public static class setContentSettings extends TLObject {
        public static final int constructor = -1250643605;
        public int flags;
        public boolean sensitive_enabled;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1250643605);
            int flag = TLObject.setFlag(this.flags, 1, this.sensitive_enabled);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
        }
    }

    public static class setGlobalPrivacySettings extends TLObject {
        public static final int constructor = 517647042;
        public TLRPC.GlobalPrivacySettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.GlobalPrivacySettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(517647042);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class setPrivacy extends TLObject {
        public static final int constructor = -906486552;
        public TLRPC.InputPrivacyKey key;
        public ArrayList<TLRPC.InputPrivacyRule> rules = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return privacyRules.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-906486552);
            this.key.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.rules);
        }
    }

    public static class setReactionsNotifySettings extends TLObject {
        public static final int constructor = 829220168;
        public TL_reactionsNotifySettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TL_reactionsNotifySettings.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(829220168);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class simBindChallenge extends TLObject {
        public static final int constructor = 2047481077;
        public int expires;
        public ArrayList<String> numbers = new ArrayList<>();
        public String token;

        public static simBindChallenge TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            simBindChallenge simbindchallenge;
            if (2047481077 != i) {
                simbindchallenge = null;
            } else {
                simbindchallenge = new simBindChallenge();
            }
            return (simBindChallenge) TLObject.TLdeserialize(simBindChallenge.class, simbindchallenge, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.token = inputSerializedData.readString(z);
            this.expires = inputSerializedData.readInt32(z);
            this.numbers = Vector.deserializeString(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2047481077);
            outputSerializedData.writeString(this.token);
            outputSerializedData.writeInt32(this.expires);
            Vector.serializeString(outputSerializedData, this.numbers);
        }
    }

    public static class simBindState extends TLObject {
        public static final int constructor = 245892240;
        public boolean bound;
        public int flags;
        public boolean primary;
        public boolean required;
        public boolean restricted;
        public int until_date;
        public boolean weak;

        public static simBindState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            simBindState simbindstate;
            if (245892240 != i) {
                simbindstate = null;
            } else {
                simbindstate = new simBindState();
            }
            return (simBindState) TLObject.TLdeserialize(simBindState.class, simbindstate, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bound = TLObject.hasFlag(readInt32, 1);
            this.primary = TLObject.hasFlag(this.flags, 2);
            this.weak = TLObject.hasFlag(this.flags, 4);
            this.required = TLObject.hasFlag(this.flags, 16);
            this.restricted = TLObject.hasFlag(this.flags, 32);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.until_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(245892240);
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
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.until_date);
            }
        }
    }

    public static class tmpPassword extends TLObject {
        public static final int constructor = -614138572;
        public byte[] tmp_password;
        public int valid_until;

        public static tmpPassword TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            tmpPassword tmppassword;
            if (-614138572 != i) {
                tmppassword = null;
            } else {
                tmppassword = new tmpPassword();
            }
            return (tmpPassword) TLObject.TLdeserialize(tmpPassword.class, tmppassword, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.tmp_password = inputSerializedData.readByteArray(z);
            this.valid_until = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-614138572);
            outputSerializedData.writeByteArray(this.tmp_password);
            outputSerializedData.writeInt32(this.valid_until);
        }
    }

    public static class toggleConnectedBotPaused extends TLObject {
        public static final int constructor = 1684934807;
        public boolean paused;
        public TLRPC.InputPeer peer;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1684934807);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.paused);
        }
    }

    public static class toggleNoPaidMessagesException extends TLObject {
        public static final int constructor = -30483850;
        public int flags;
        public TLRPC.InputPeer parent_peer;
        public boolean refund_charged;
        public boolean require_payment;
        public TLRPC.InputUser user_id;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-30483850);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.refund_charged);
            this.flags = flag;
            if (this.parent_peer == null) {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.require_payment);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.parent_peer.serializeToStream(outputSerializedData);
            }
            this.user_id.serializeToStream(outputSerializedData);
        }
    }

    public static class toggleSponsoredMessages extends TLObject {
        public static final int constructor = -1176919155;
        public boolean enabled;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1176919155);
            outputSerializedData.writeBool(this.enabled);
        }
    }

    public static class toggleUsername extends TLObject {
        public static final int constructor = 1490465654;
        public boolean active;
        public String username;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1490465654);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeBool(this.active);
        }
    }

    public static class unregisterDevice extends TLObject {
        public static final int constructor = 1779249670;
        public ArrayList<Long> other_uids = new ArrayList<>();
        public String token;
        public int token_type;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1779249670);
            outputSerializedData.writeInt32(this.token_type);
            outputSerializedData.writeString(this.token);
            Vector.serializeLong(outputSerializedData, this.other_uids);
        }
    }

    public static class updateBirthday extends TLObject {
        public static final int constructor = -865203183;
        public TL_birthday birthday;
        public int flags;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-865203183);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.birthday.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class updateBusinessAwayMessage extends TLObject {
        public static final int constructor = -1570078811;
        public int flags;
        public TL_inputBusinessAwayMessage message;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1570078811);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.message.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class updateBusinessGreetingMessage extends TLObject {
        public static final int constructor = 1724755908;
        public int flags;
        public TL_inputBusinessGreetingMessage message;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1724755908);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.message.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class updateBusinessIntro extends TLObject {
        public static final int constructor = -1508585420;
        public int flags;
        public TL_inputBusinessIntro intro;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1508585420);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.intro.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class updateBusinessLocation extends TLObject {
        public static final int constructor = -1637149926;
        public String address;
        public int flags;
        public TLRPC.InputGeoPoint geo_point;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1637149926);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.geo_point.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.address);
            }
        }
    }

    public static class updateBusinessWorkHours extends TLObject {
        public static final int constructor = 1258348646;
        public TL_businessWorkHours business_work_hours;
        public int flags;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1258348646);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.business_work_hours.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class updateColor extends TLObject {
        public static final int constructor = 1749885262;
        public TLRPC.PeerColor color;
        public int flags;
        public boolean for_profile;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1749885262);
            int flag = TLObject.setFlag(this.flags, 2, this.for_profile);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.color.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class updateConnectedBot extends TLObject {
        public static final int constructor = 1721797758;
        public TLRPC.InputUser bot;
        public boolean deleted;
        public int flags;
        public TL_inputBusinessBotRecipients recipients;
        public TL_businessBotRights rights;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1721797758);
            int flag = TLObject.setFlag(this.flags, 2, this.deleted);
            this.flags = flag;
            if (this.rights != null) {
                z = true;
            } else {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 1, z);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.rights.serializeToStream(outputSerializedData);
            }
            this.bot.serializeToStream(outputSerializedData);
            this.recipients.serializeToStream(outputSerializedData);
        }
    }

    public static class updateDeviceLocked extends TLObject {
        public static final int constructor = 954152242;
        public int period;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(954152242);
            outputSerializedData.writeInt32(this.period);
        }
    }

    public static class updateEmojiStatus extends TLObject {
        public static final int constructor = -70001045;
        public TLRPC.EmojiStatus emoji_status;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-70001045);
            this.emoji_status.serializeToStream(outputSerializedData);
        }
    }

    public static class updateNotifySettings extends TLObject {
        public static final int constructor = -2067899501;
        public TLRPC.InputNotifyPeer peer;
        public TLRPC.TL_inputPeerNotifySettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2067899501);
            this.peer.serializeToStream(outputSerializedData);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class updatePasswordSettings extends TLObject {
        public static final int constructor = -1516564433;
        public passwordInputSettings new_settings;
        public TLRPC.InputCheckPasswordSRP password;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1516564433);
            this.password.serializeToStream(outputSerializedData);
            this.new_settings.serializeToStream(outputSerializedData);
        }
    }

    public static class updatePersonalChannel extends TLObject {
        public static final int constructor = -649919008;
        public TLRPC.InputChannel channel;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-649919008);
            this.channel.serializeToStream(outputSerializedData);
        }
    }

    public static class updateProfile extends TLObject {
        public static final int constructor = 2018596725;
        public String about;
        public String first_name;
        public int flags;
        public String last_name;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2018596725);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.first_name);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.last_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.about);
            }
        }
    }

    public static class updateSimBindState extends TLRPC.Update {
        public static final int constructor = -978470203;
        public simBindState state;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.state = simBindState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-978470203);
            this.state.serializeToStream(outputSerializedData);
        }
    }

    public static class updateStatus extends TLObject {
        public static final int constructor = 1713919532;
        public boolean offline;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1713919532);
            outputSerializedData.writeBool(this.offline);
        }
    }

    public static class updateTheme extends TLObject {
        public static final int constructor = 1555261397;
        public TLRPC.InputDocument document;
        public int flags;
        public String format;
        public TLRPC.TL_inputThemeSettings settings;
        public String slug;
        public TLRPC.InputTheme theme;
        public String title;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1555261397);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.format);
            this.theme.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.slug);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.settings.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class updateUsername extends TLObject {
        public static final int constructor = 1040964988;
        public String username;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1040964988);
            outputSerializedData.writeString(this.username);
        }
    }

    public static class uploadRingtone extends TLObject {
        public static final int constructor = -2095414366;
        public TLRPC.InputFile file;
        public String file_name;
        public String mime_type;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2095414366);
            this.file.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
        }
    }

    public static class uploadTheme extends TLObject {
        public static final int constructor = 473805619;
        public TLRPC.InputFile file;
        public String file_name;
        public int flags;
        public String mime_type;
        public TLRPC.InputFile thumb;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(473805619);
            outputSerializedData.writeInt32(this.flags);
            this.file.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.thumb.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.mime_type);
        }
    }

    public static class uploadWallPaper extends TLObject {
        public static final int constructor = -578472351;
        public TLRPC.InputFile file;
        public String mime_type;
        public TLRPC.TL_wallPaperSettings settings;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-578472351);
            this.file.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.mime_type);
            this.settings.serializeToStream(outputSerializedData);
        }
    }

    public static class verifyEmail extends TLObject {
        public static final int constructor = 53322959;
        public TLRPC.EmailVerifyPurpose purpose;
        public TLRPC.EmailVerification verification;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return EmailVerified.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(53322959);
            this.purpose.serializeToStream(outputSerializedData);
            this.verification.serializeToStream(outputSerializedData);
        }
    }

    public static class verifyPhone extends TLObject {
        public static final int constructor = 1305716726;
        public String phone_code;
        public String phone_code_hash;
        public String phone_number;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1305716726);
            outputSerializedData.writeString(this.phone_number);
            outputSerializedData.writeString(this.phone_code_hash);
            outputSerializedData.writeString(this.phone_code);
        }
    }

    public static class webAuthorizations extends TLObject {
        public static final int constructor = -313079300;
        public ArrayList<TLRPC.TL_webAuthorization> authorizations = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static webAuthorizations TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            webAuthorizations webauthorizations;
            if (-313079300 != i) {
                webauthorizations = null;
            } else {
                webauthorizations = new webAuthorizations();
            }
            return (webAuthorizations) TLObject.TLdeserialize(webAuthorizations.class, webauthorizations, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.authorizations = Vector.deserialize(inputSerializedData, new zpb((byte) 0), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-313079300);
            Vector.serialize(outputSerializedData, this.authorizations);
            Vector.serialize(outputSerializedData, this.users);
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
            this.chats = Vector.deserialize(inputSerializedData, new spb((byte) 3), z);
            this.users = Vector.deserialize(inputSerializedData, new zma((byte) 27), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1936029524);
            this.media.serializeToStream(outputSerializedData);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class Tl_getUniqueGiftChatThemes extends TLMethod<ChatThemes> {
        public static final int constructor = -466818615;
        public long hash;
        public int limit;
        public String offset;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-466818615);
            outputSerializedData.writeString(this.offset);
            outputSerializedData.writeInt32(this.limit);
            outputSerializedData.writeInt64(this.hash);
        }

        @Override
        public ChatThemes deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return ChatThemes.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class confirmBotConnection extends TLMethod<TLRPC.Bool> {
        public static final int constructor = 1743593320;
        public TLRPC.InputUser bot_id;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            this.bot_id.serializeToStream(outputSerializedData);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class confirmSimBind extends TLMethod<TLRPC.Updates> {
        public static final int constructor = 1840987710;
        public int flags;
        public String phone_code;
        public String phone_code_hash;
        public inputSimInfo sim;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1840987710);
            int i = this.flags;
            if (this.sim != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.phone_code_hash);
            outputSerializedData.writeString(this.phone_code);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.sim.serializeToStream(outputSerializedData);
            }
        }

        @Override
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class confirmSimBindOutbound extends TLMethod<TLRPC.Updates> {
        public static final int constructor = -169499005;
        public String token;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-169499005);
            outputSerializedData.writeString(this.token);
        }

        @Override
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class deletePasskey extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -172665281;
        public String id;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-172665281);
            outputSerializedData.writeString(this.id);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class deleteWebBrowserSettingsExceptions extends TLMethod<WebBrowserSettings> {
        public static final int constructor = -2036304291;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2036304291);
        }

        @Override
        public WebBrowserSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class finishPasskeyLogin extends TLMethod<TLRPC.auth_Authorization> {
        public static final int constructor = -1739084537;
        public inputPasskeyCredentialPublicKey credential;
        public int flags;
        public long from_auth_key_id;
        public int from_dc_id;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1739084537);
            outputSerializedData.writeInt32(this.flags);
            this.credential.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.from_dc_id);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.from_auth_key_id);
            }
        }

        @Override
        public TLRPC.auth_Authorization deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getChatThemes extends TLMethod<Themes> {
        public static final int constructor = -700916087;
        public long hash;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-700916087);
            outputSerializedData.writeInt64(this.hash);
        }

        @Override
        public Themes deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return Themes.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getPasskeys extends TLMethod<Passkeys> {
        public static final int constructor = -367063982;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-367063982);
        }

        @Override
        public Passkeys deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return Passkeys.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getPassword extends TLMethod<Password> {
        public static final int constructor = 1418342645;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1418342645);
        }

        @Override
        public Password deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return Password.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getSimBindState extends TLMethod<TLRPC.Updates> {
        public static final int constructor = 1317694125;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1317694125);
        }

        @Override
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getWebBrowserSettings extends TLMethod<WebBrowserSettings> {
        public static final int constructor = 1449482088;
        public long hash;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1449482088);
            outputSerializedData.writeInt64(this.hash);
        }

        @Override
        public WebBrowserSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getWebPagePreview extends TLMethod<webPagePreview> {
        public static final int constructor = 1460498287;
        public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
        public int flags;
        public String message;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1460498287);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeString(this.message);
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.entities);
            }
        }

        @Override
        public webPagePreview deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return webPagePreview.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class initPasskeyLogin extends TLMethod<passkeyLoginOptions> {
        public static final int constructor = 1368051895;
        public String api_hash;
        public int api_id;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1368051895);
            outputSerializedData.writeInt32(this.api_id);
            outputSerializedData.writeString(this.api_hash);
        }

        @Override
        public passkeyLoginOptions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return passkeyLoginOptions.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class initPasskeyRegistration extends TLMethod<passkeyRegistrationOptions> {
        public static final int constructor = 1117079528;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1117079528);
        }

        @Override
        public passkeyRegistrationOptions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return passkeyRegistrationOptions.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class registerPasskey extends TLMethod<Passkey> {
        public static final int constructor = 1437867990;
        public inputPasskeyCredentialPublicKey credential;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1437867990);
            this.credential.serializeToStream(outputSerializedData);
        }

        @Override
        public Passkey deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return Passkey.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class reportSimBindDiagnostics extends TLMethod<TLRPC.Updates> {
        public static final int constructor = 19231714;
        public ArrayList<inputSimBindDiagnosticEvent> events = new ArrayList<>();

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(19231714);
            Vector.serialize(outputSerializedData, this.events);
        }

        @Override
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class reportSimState extends TLMethod<TLRPC.Updates> {
        public static final int constructor = 65628344;
        public int flags;
        public inputSimInfo sim;
        public boolean sim_changed;
        public boolean sim_present;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(65628344);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.sim_present);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sim_changed);
            this.flags = flag2;
            if (this.sim == null) {
                z = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.sim.serializeToStream(outputSerializedData);
            }
        }

        @Override
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class requestSimBind extends TLMethod<TLRPC.auth_SentCode> {
        public static final int constructor = -1882636409;
        public TLRPC.TL_codeSettings settings;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1882636409);
            this.settings.serializeToStream(outputSerializedData);
        }

        @Override
        public TLRPC.auth_SentCode deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class requestSimBindOutbound extends TLMethod<simBindChallenge> {
        public static final int constructor = -456532258;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-456532258);
        }

        @Override
        public simBindChallenge deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return simBindChallenge.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class toggleWebBrowserSettingsException extends TLMethod<TLRPC.Updates> {
        public static final int constructor = 1626161705;
        public boolean delete;
        public int flags;
        public boolean open_external_browser;
        public String url;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1626161705);
            int flag = TLObject.setFlag(this.flags, 2, this.delete);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeBool(this.open_external_browser);
            }
            outputSerializedData.writeString(this.url);
        }

        @Override
        public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class updateWebBrowserSettings extends TLMethod<WebBrowserSettings> {
        public static final int constructor = -1696627970;
        public boolean display_close_button;
        public int flags;
        public boolean open_external_browser;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.open_external_browser = TLObject.hasFlag(readInt32, 1);
            this.display_close_button = TLObject.hasFlag(this.flags, 2);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1696627970);
            int flag = TLObject.setFlag(this.flags, 1, this.open_external_browser);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.display_close_button);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }

        @Override
        public WebBrowserSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_reactionNotificationsFromAll extends ReactionNotificationsFrom {
        public static final int constructor = 1268654752;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1268654752);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_reactionNotificationsFromContacts extends ReactionNotificationsFrom {
        public static final int constructor = -1161583078;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1161583078);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }

    public static class TL_chatThemesNotModified extends ChatThemes {
        public static final int constructor = -535699004;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-535699004);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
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
