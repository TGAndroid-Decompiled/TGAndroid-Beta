package org.telegram.tgnet.tl;

import android.graphics.Path;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_bots {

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

    public static class TL_botInfoEmpty_layer48 extends wsb {
        public static final int constructor = -1154598962;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1154598962);
        }
    }

    public static class TL_botInfo_layer131 extends xsb {
        public static final int constructor = -1729618630;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt32(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new rfe((byte) 0), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1729618630);
            outputSerializedData.writeInt32((int) this.user_id);
            outputSerializedData.writeString(this.description);
            Vector.serialize(outputSerializedData, this.commands);
        }
    }

    public static class TL_botInfo_layer139 extends xsb {
        public static final int constructor = 460632885;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt64(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new rfe((byte) 0), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(460632885);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeString(this.description);
            Vector.serialize(outputSerializedData, this.commands);
        }
    }

    public static class TL_botInfo_layer140 extends xsb {
        public static final int constructor = -468280483;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt64(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new rfe((byte) 0), z);
            this.menu_button = rtb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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

    public static class TL_botInfo_layer48 extends xsb {
        public static final int constructor = 164583517;
        private int version;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.user_id = inputSerializedData.readInt32(z);
            this.version = inputSerializedData.readInt32(z);
            inputSerializedData.readString(z);
            this.description = inputSerializedData.readString(z);
            this.commands = Vector.deserialize(inputSerializedData, new rfe((byte) 0), z);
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
                this.placeholder_svg_path = uqb.b(uqb.a(readByteArray));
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

    public static class botVerification_layer229 extends xtb {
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
}
