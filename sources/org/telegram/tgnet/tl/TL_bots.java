package org.telegram.tgnet.tl;

import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_payments;
public class TL_bots {

    public static abstract class BotInfo extends TLObject {
        public botAppSettings app_settings;
        public ArrayList<TLRPC.BotCommand> commands = new ArrayList<>();
        public String description;
        public TLRPC.Document description_document;
        public TLRPC.Photo description_photo;
        public int flags;
        public boolean has_preview_medias;
        public BotMenuButton menu_button;
        public String privacy_policy_url;
        public long user_id;
        public BotVerifierSettings verifier_settings;
        public int version;

        public static BotInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (BotInfo) TLObject.TLdeserialize(BotInfo.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static BotInfo fromConstructor(int i) {
            switch (i) {
                case -2109505932:
                    return new TL_botInfo_layer192();
                case -1892676777:
                    return new TL_botInfo_layer185();
                case -1729618630:
                    return new TL_botInfo_layer131();
                case -1154598962:
                    return new TL_botInfoEmpty_layer48();
                case -468280483:
                    return new TL_botInfo_layer140();
                case 164583517:
                    return new TL_botInfo_layer48();
                case 460632885:
                    return new TL_botInfo_layer139();
                case 912290611:
                    return new TL_botInfo_layer195();
                case 1300890265:
                    return new TL_botInfo();
                default:
                    return null;
            }
        }
    }

    public static abstract class BotMenuButton extends TLObject {
        public static BotMenuButton TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_botMenuButton;
            if (i != -944407322) {
                if (i != 1113113093) {
                    if (i != 1966318984) {
                        tL_botMenuButton = null;
                    } else {
                        tL_botMenuButton = new TL_botMenuButtonDefault();
                    }
                } else {
                    tL_botMenuButton = new TL_botMenuButtonCommands();
                }
            } else {
                tL_botMenuButton = new TL_botMenuButton();
            }
            return (BotMenuButton) TLObject.TLdeserialize(BotMenuButton.class, tL_botMenuButton, inputSerializedData, i, z);
        }
    }

    public static class BotVerification extends TLObject {
        public static final int constructor = -147976487;
        public long bot_id;
        public TLRPC.TL_textWithEntities description;
        public long icon;

        public static BotVerification TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject botVerification;
            if (i != -147976487) {
                if (i != -113453988) {
                    botVerification = null;
                } else {
                    botVerification = new botVerification_layer229();
                }
            } else {
                botVerification = new BotVerification();
            }
            return (BotVerification) TLObject.TLdeserialize(BotVerification.class, botVerification, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.bot_id = inputSerializedData.readInt64(z);
            this.icon = inputSerializedData.readInt64(z);
            this.description = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-147976487);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeInt64(this.icon);
            this.description.serializeToStream(outputSerializedData);
        }
    }

    public static abstract class BotVerifierSettings extends TLObject {
        public static final int constructor = -1328716265;
        public boolean can_modify_custom_description;
        public String company;
        public TLRPC.TL_textWithEntities custom_description;
        public int flags;
        public long icon;

        public static BotVerifierSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (BotVerifierSettings) TLObject.TLdeserialize(BotVerifierSettings.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static BotVerifierSettings fromConstructor(int i) {
            if (i != -1591021569) {
                if (i != -1328716265) {
                    return null;
                }
                return new TL_botVerifierSettings_layer229();
            }
            return new TL_botVerifierSettings();
        }
    }

    public static class TL_botInfo extends BotInfo {
        public static final int constructor = 1300890265;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_preview_medias = TLObject.hasFlag(readInt32, 64);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button = BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.privacy_policy_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.app_settings = botAppSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.verifier_settings = BotVerifierSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1300890265);
            int flag = TLObject.setFlag(this.flags, 64, this.has_preview_medias);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.commands);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeString(this.privacy_policy_url);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.app_settings.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.verifier_settings.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_botInfoEmpty_layer48 extends TL_botInfo {
        public static final int constructor = -1154598962;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1154598962);
        }
    }

    public static class TL_botInfo_layer131 extends TL_botInfo {
        public static final int constructor = -1729618630;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt32(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1729618630);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeString(this.description);
            Vector.serialize(outputSerializedData, this.commands);
        }
    }

    public static class TL_botInfo_layer139 extends BotInfo {
        public static final int constructor = 460632885;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt64(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(460632885);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeString(this.description);
            Vector.serialize(outputSerializedData, this.commands);
        }
    }

    public static class TL_botInfo_layer140 extends TL_botInfo {
        public static final int constructor = -468280483;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt64(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
            this.menu_button = BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-468280483);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeString(this.description);
            Vector.serialize(outputSerializedData, this.commands);
            this.menu_button.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_botInfo_layer185 extends TL_botInfo {
        public static final int constructor = -1892676777;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_preview_medias = TLObject.hasFlag(readInt32, 64);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button = BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1892676777);
            int flag = TLObject.setFlag(this.flags, 64, this.has_preview_medias);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.commands);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_botInfo_layer192 extends TL_botInfo {
        public static final int constructor = -2109505932;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_preview_medias = TLObject.hasFlag(readInt32, 64);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button = BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.privacy_policy_url = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2109505932);
            int flag = TLObject.setFlag(this.flags, 64, this.has_preview_medias);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.commands);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeString(this.privacy_policy_url);
            }
        }
    }

    public static class TL_botInfo_layer195 extends TL_botInfo {
        public static final int constructor = 912290611;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.has_preview_medias = TLObject.hasFlag(readInt32, 64);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button = BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.privacy_policy_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.app_settings = botAppSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(912290611);
            int flag = TLObject.setFlag(this.flags, 64, this.has_preview_medias);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.user_id);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.commands);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.menu_button.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeString(this.privacy_policy_url);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.app_settings.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_botInfo_layer48 extends TL_botInfo {
        public static final int constructor = 164583517;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new uzb((byte) 11), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(164583517);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeInt32(this.version);
            outputSerializedData.writeString("");
            outputSerializedData.writeString(this.description);
            Vector.serialize(outputSerializedData, this.commands);
        }
    }

    public static class TL_botMenuButton extends BotMenuButton {
        public static final int constructor = -944407322;
        public String text;
        public String url;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.text = inputSerializedData.readString(z);
            this.url = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-944407322);
            outputSerializedData.writeString(this.text);
            outputSerializedData.writeString(this.url);
        }
    }

    public static class TL_botMenuButtonCommands extends BotMenuButton {
        public static final int constructor = 1113113093;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1113113093);
        }
    }

    public static class TL_botMenuButtonDefault extends BotMenuButton {
        public static final int constructor = 1966318984;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1966318984);
        }
    }

    public static class TL_botProfileWidget extends TLObject {
        public static final int constructor = 2082111522;
        public boolean background_query;
        public boolean can_query;
        public String chat_data;
        public int flags;
        public byte[] payload;
        public String public_data;
        public long public_data_hash;

        public static TL_botProfileWidget TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_botProfileWidget tL_botProfileWidget;
            if (2082111522 != i) {
                tL_botProfileWidget = null;
            } else {
                tL_botProfileWidget = new TL_botProfileWidget();
            }
            return (TL_botProfileWidget) TLObject.TLdeserialize(TL_botProfileWidget.class, tL_botProfileWidget, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_query = TLObject.hasFlag(readInt32, 1);
            this.background_query = TLObject.hasFlag(this.flags, 2);
            this.payload = inputSerializedData.readByteArray(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.public_data = inputSerializedData.readString(z);
                this.public_data_hash = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.chat_data = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(2082111522);
            boolean z2 = true;
            int flag = TLObject.setFlag(this.flags, 1, this.can_query);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.background_query);
            this.flags = flag2;
            if (this.public_data != null) {
                z = true;
            } else {
                z = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z);
            this.flags = flag3;
            if (this.chat_data == null) {
                z2 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 8, z2);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeByteArray(this.payload);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.public_data);
                outputSerializedData.writeInt64(this.public_data_hash);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.chat_data);
            }
        }
    }

    public static class TL_botVerifierSettings extends BotVerifierSettings {
        public static final int constructor = -1591021569;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_modify_custom_description = TLObject.hasFlag(readInt32, 2);
            this.icon = inputSerializedData.readInt64(z);
            this.company = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.custom_description = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1591021569);
            int i = this.flags;
            if (this.custom_description != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.can_modify_custom_description);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.icon);
            outputSerializedData.writeString(this.company);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.custom_description.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_botVerifierSettings_layer229 extends TL_botVerifierSettings {
        public static final int constructor = -1328716265;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.can_modify_custom_description = TLObject.hasFlag(readInt32, 2);
            this.icon = inputSerializedData.readInt64(z);
            this.company = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                this.custom_description = tL_textWithEntities;
                tL_textWithEntities.text = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1328716265);
            int i = this.flags;
            if (this.custom_description != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.can_modify_custom_description);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeInt64(this.icon);
            outputSerializedData.writeString(this.company);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.custom_description.text);
            }
        }
    }

    public static class TL_updateBotMenuButton extends TLRPC.Update {
        public static final int constructor = 347625491;
        public long bot_id;
        public BotMenuButton button;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.bot_id = inputSerializedData.readInt64(z);
            this.button = BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(347625491);
            outputSerializedData.writeInt64(this.bot_id);
            this.button.serializeToStream(outputSerializedData);
        }
    }

    public static class addPreviewMedia extends TLObject {
        public static final int constructor = 397326170;
        public TLRPC.InputUser bot;
        public String lang_code = "";
        public TLRPC.InputMedia media;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return botPreviewMedia.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(397326170);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.lang_code);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    public static class allowSendMessage extends TLObject {
        public static final int constructor = -248323089;
        public TLRPC.InputUser bot;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-248323089);
            this.bot.serializeToStream(outputSerializedData);
        }
    }

    public static class botAppSettings extends TLObject {
        public static final int constructor = -912582320;
        public int background_color;
        public int background_dark_color;
        public int flags;
        public int header_color;
        public int header_dark_color;
        public byte[] placeholder_path;
        public Path placeholder_svg_path;

        public static botAppSettings TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            botAppSettings botappsettings;
            if (-912582320 != i) {
                botappsettings = null;
            } else {
                botappsettings = new botAppSettings();
            }
            return (botAppSettings) TLObject.TLdeserialize(botAppSettings.class, botappsettings, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                byte[] readByteArray = inputSerializedData.readByteArray(z);
                this.placeholder_path = readByteArray;
                this.placeholder_svg_path = pyb.b(pyb.a(readByteArray));
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.background_color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.background_dark_color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.header_color = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.header_dark_color = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-912582320);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeByteArray(this.placeholder_path);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.background_color);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt32(this.background_dark_color);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.header_color);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt32(this.header_dark_color);
            }
        }
    }

    public static class botPreviewMedia extends TLObject {
        public static final int constructor = 602479523;
        public int date;
        public TLRPC.MessageMedia media;

        public static botPreviewMedia TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            botPreviewMedia botpreviewmedia;
            if (602479523 != i) {
                botpreviewmedia = null;
            } else {
                botpreviewmedia = new botPreviewMedia();
            }
            return (botPreviewMedia) TLObject.TLdeserialize(botPreviewMedia.class, botpreviewmedia, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.date = inputSerializedData.readInt32(z);
            this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(602479523);
            outputSerializedData.writeInt32(this.date);
            this.media.serializeToStream(outputSerializedData);
        }
    }

    public static class botVerification_layer229 extends BotVerification {
        public static final int constructor = -113453988;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.bot_id = inputSerializedData.readInt64(z);
            this.icon = inputSerializedData.readInt64(z);
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            this.description = tL_textWithEntities;
            tL_textWithEntities.text = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            String str;
            outputSerializedData.writeInt32(-113453988);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeInt64(this.icon);
            TLRPC.TL_textWithEntities tL_textWithEntities = this.description;
            if (tL_textWithEntities == null) {
                str = "";
            } else {
                str = tL_textWithEntities.text;
            }
            outputSerializedData.writeString(str);
        }
    }

    public static class canSendMessage extends TLObject {
        public static final int constructor = 324662502;
        public TLRPC.InputUser bot;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(324662502);
            this.bot.serializeToStream(outputSerializedData);
        }
    }

    public static class checkDownloadFileParams extends TLObject {
        public static final int constructor = 1342666121;
        public TLRPC.InputUser bot;
        public String file_name;
        public String url;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1342666121);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.file_name);
            outputSerializedData.writeString(this.url);
        }
    }

    public static class deletePreviewMedia extends TLObject {
        public static final int constructor = 755054003;
        public TLRPC.InputUser bot;
        public String lang_code = "";
        public ArrayList<TLRPC.InputMedia> media = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(755054003);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.lang_code);
            Vector.serialize(outputSerializedData, this.media);
        }
    }

    public static class editPreviewMedia extends TLObject {
        public static final int constructor = -2061148049;
        public TLRPC.InputUser bot;
        public String lang_code = "";
        public TLRPC.InputMedia media;
        public TLRPC.InputMedia new_media;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return botPreviewMedia.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2061148049);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.lang_code);
            this.media.serializeToStream(outputSerializedData);
            this.new_media.serializeToStream(outputSerializedData);
        }
    }

    public static class exportedBotToken extends TLObject {
        public static final int constructor = 1012971041;
        public String token;

        public static exportedBotToken TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            exportedBotToken exportedbottoken;
            if (1012971041 != i) {
                exportedbottoken = null;
            } else {
                exportedbottoken = new exportedBotToken();
            }
            return (exportedBotToken) TLObject.TLdeserialize(exportedBotToken.class, exportedbottoken, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.token = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1012971041);
            outputSerializedData.writeString(this.token);
        }
    }

    public static class getAdminedBots extends TLObject {
        public static final int constructor = -1334764157;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return Vector.TLDeserialize(inputSerializedData, i, z, new gzb((byte) 5));
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1334764157);
        }
    }

    public static class getBotInfo extends TLObject {
        public static final int constructor = -589753091;
        public TLRPC.InputUser bot;
        public int flags;
        public String lang_code;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return BotInfo.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-589753091);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.bot.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.lang_code);
        }
    }

    public static class getBotMenuButton extends TLObject {
        public static final int constructor = -1671369944;
        public TLRPC.InputUser user_id;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return BotMenuButton.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1671369944);
            this.user_id.serializeToStream(outputSerializedData);
        }
    }

    public static class getBotRecommendations extends TLObject {
        public static final int constructor = -1581840363;
        public TLRPC.InputUser bot;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Users.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1581840363);
            this.bot.serializeToStream(outputSerializedData);
        }
    }

    public static class getPopularAppBots extends TLObject {
        public static final int constructor = -1034878574;
        public int limit;
        public String offset;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return popularAppBots.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1034878574);
            outputSerializedData.writeString(this.offset);
            outputSerializedData.writeInt32(this.limit);
        }
    }

    public static class getPreviewInfo extends TLObject {
        public static final int constructor = 1111143341;
        public TLRPC.InputUser bot;
        public String lang_code = "";

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return previewInfo.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1111143341);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.lang_code);
        }
    }

    public static class getPreviewMedias extends TLObject {
        public static final int constructor = -1566222003;
        public TLRPC.InputUser bot;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return Vector.TLDeserialize(inputSerializedData, i, z, new uzb((byte) 12));
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1566222003);
            this.bot.serializeToStream(outputSerializedData);
        }
    }

    public static class invokeWebViewCustomMethod extends TLObject {
        public static final int constructor = 142591463;
        public TLRPC.InputUser bot;
        public String custom_method;
        public TLRPC.TL_dataJSON params;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(142591463);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.custom_method);
            this.params.serializeToStream(outputSerializedData);
        }
    }

    public static class popularAppBots extends TLObject {
        public static final int constructor = 428978491;
        public int flags;
        public String next_offset;
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static popularAppBots TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            popularAppBots popularappbots;
            if (428978491 != i) {
                popularappbots = null;
            } else {
                popularappbots = new popularAppBots();
            }
            return (popularAppBots) TLObject.TLdeserialize(popularAppBots.class, popularappbots, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.next_offset = inputSerializedData.readString(z);
            }
            this.users = Vector.deserialize(inputSerializedData, new gzb((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(428978491);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.next_offset);
            }
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class previewInfo extends TLObject {
        public static final int constructor = 212278628;
        public ArrayList<botPreviewMedia> media = new ArrayList<>();
        public ArrayList<String> lang_codes = new ArrayList<>();

        public static previewInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            previewInfo previewinfo;
            if (212278628 != i) {
                previewinfo = null;
            } else {
                previewinfo = new previewInfo();
            }
            return (previewInfo) TLObject.TLdeserialize(previewInfo.class, previewinfo, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.media = Vector.deserialize(inputSerializedData, new uzb((byte) 12), z);
            this.lang_codes = Vector.deserializeString(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(212278628);
            Vector.serialize(outputSerializedData, this.media);
            Vector.serializeString(outputSerializedData, this.lang_codes);
        }
    }

    public static class reorderPreviewMedias extends TLObject {
        public static final int constructor = -1238895702;
        public TLRPC.InputUser bot;
        public String lang_code = "";
        public ArrayList<TLRPC.InputMedia> order = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1238895702);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.lang_code);
            Vector.serialize(outputSerializedData, this.order);
        }
    }

    public static class reorderUsernames extends TLObject {
        public static final int constructor = -1760972350;
        public TLRPC.InputUser bot;
        public ArrayList<String> order = new ArrayList<>();

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1760972350);
            this.bot.serializeToStream(outputSerializedData);
            Vector.serializeString(outputSerializedData, this.order);
        }
    }

    public static class requestedButton extends TLObject {
        public static final int constructor = -247743273;
        public String webapp_req_id;

        public static requestedButton TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            requestedButton requestedbutton;
            if (-247743273 != i) {
                requestedbutton = null;
            } else {
                requestedbutton = new requestedButton();
            }
            return (requestedButton) TLObject.TLdeserialize(requestedButton.class, requestedbutton, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.webapp_req_id = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-247743273);
            outputSerializedData.writeString(this.webapp_req_id);
        }
    }

    public static class setBotInfo extends TLObject {
        public static final int constructor = -1193502914;
        public String about;
        public TLRPC.InputUser bot;
        public String description;
        public TLRPC.InputDocument description_document;
        public TLRPC.InputPhoto description_photo;
        public int flags;
        public String lang_code;
        public String name;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1193502914);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.bot.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.lang_code);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.name);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.about);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.description_photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.description_document.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class setBotMenuButton extends TLObject {
        public static final int constructor = 1157944655;
        public BotMenuButton button;
        public TLRPC.InputUser user_id;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1157944655);
            this.user_id.serializeToStream(outputSerializedData);
            this.button.serializeToStream(outputSerializedData);
        }
    }

    public static class toggleUserEmojiStatusPermission extends TLObject {
        public static final int constructor = 115237778;
        public TLRPC.InputUser bot;
        public boolean enabled;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(115237778);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeBool(this.enabled);
        }
    }

    public static class toggleUsername extends TLObject {
        public static final int constructor = 87861619;
        public boolean active;
        public TLRPC.InputUser bot;
        public String username;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(87861619);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.username);
            outputSerializedData.writeBool(this.active);
        }
    }

    public static class updateStarRefProgram extends TLObject {
        public static final int constructor = 2005621427;
        public TLRPC.InputUser bot;
        public int commission_permille;
        public int duration_months;
        public int flags;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TL_payments.starRefProgram.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2005621427);
            outputSerializedData.writeInt32(this.flags);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.commission_permille);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.duration_months);
            }
        }
    }

    public static class TL_bots_addUsername extends TLMethod<TLRPC.Bool> {
        public static final int constructor = 889307274;
        public TLRPC.InputUser bot;
        public String username;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(889307274);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.username);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class TL_bots_removeUsername extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -956033923;
        public TLRPC.InputUser bot;
        public String username;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-956033923);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.username);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class checkUsername extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -2014174821;
        public String username;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2014174821);
            outputSerializedData.writeString(this.username);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class createBot extends TLMethod<TLRPC.User> {
        public static final int constructor = -441352405;
        public int flags;
        public TLRPC.InputUser manager_id;
        public String name;
        public String username;
        public boolean via_deeplink;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-441352405);
            int flag = TLObject.setFlag(this.flags, 1, this.via_deeplink);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.name);
            outputSerializedData.writeString(this.username);
            this.manager_id.serializeToStream(outputSerializedData);
        }

        @Override
        public TLRPC.User deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class editProfileWidgetChatData extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -54385831;
        public String chat_data;
        public TLRPC.InputUser user_id;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-54385831);
            this.user_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.chat_data);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class editProfileWidgetData extends TLMethod<TLRPC.Bool> {
        public static final int constructor = 905942386;
        public int cache_time;
        public int flags;
        public String public_data;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(905942386);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.cache_time);
            }
            outputSerializedData.writeString(this.public_data);
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class exportBotToken extends TLMethod<exportedBotToken> {
        public static final int constructor = 6533257;
        public long bot_id;
        public boolean revoke;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(6533257);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeBool(this.revoke);
        }

        @Override
        public exportedBotToken deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return exportedBotToken.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getProfileWidgetPublicData extends TLMethod<TLRPC.messages_WidgetPublicData> {
        public static final int constructor = 1923143539;
        public TLRPC.InputUser bot;
        public long hash;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1923143539);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.hash);
        }

        @Override
        public TLRPC.messages_WidgetPublicData deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.messages_WidgetPublicData.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getProfileWidgetQueryAnswer extends TLMethod<TLRPC.TL_messages_botWidgetQueryAnswer> {
        public static final int constructor = -2055962508;
        public TLRPC.InputUser bot;
        public byte[] data;
        public TLRPC.WidgetQueryType query_type;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2055962508);
            this.bot.serializeToStream(outputSerializedData);
            this.query_type.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.data);
        }

        @Override
        public TLRPC.TL_messages_botWidgetQueryAnswer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_messages_botWidgetQueryAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class getRequestedWebViewButton extends TLMethod<TL_keyboard.KeyboardButton> {
        public static final int constructor = -1088047117;
        public TLRPC.InputUser bot;
        public String webapp_req_id;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1088047117);
            this.bot.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.webapp_req_id);
        }

        @Override
        public TL_keyboard.KeyboardButton deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public static class setCustomVerification extends TLMethod<TLRPC.Bool> {
        public static final int constructor = -191600809;
        public TLRPC.InputUser bot;
        public TLRPC.TL_textWithEntities custom_description;
        public boolean enabled;
        public int flags;
        public TLRPC.InputPeer peer;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-191600809);
            int i = this.flags;
            boolean z2 = false;
            if (this.bot != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.enabled);
            this.flags = flag2;
            if (this.custom_description != null) {
                z2 = true;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z2);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.bot.serializeToStream(outputSerializedData);
            }
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.custom_description.serializeToStream(outputSerializedData);
            }
        }

        @Override
        public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
