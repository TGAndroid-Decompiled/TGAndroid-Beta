package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_fragment {

    public static class AssignUsernameResult extends TLObject {
        public static AssignUsernameResult TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_assignUsernameResultWallet;
            if (i != -150084943) {
                if (i != 1352137268) {
                    tL_assignUsernameResultWallet = null;
                } else {
                    tL_assignUsernameResultWallet = new TL_assignUsernameResultAssigned();
                }
            } else {
                tL_assignUsernameResultWallet = new TL_assignUsernameResultWallet();
            }
            return (AssignUsernameResult) TLObject.TLdeserialize(AssignUsernameResult.class, tL_assignUsernameResultWallet, inputSerializedData, i, z);
        }
    }

    public static class InputCollectible extends TLObject {
        public static InputCollectible TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_inputCollectiblePhone;
            if (i != -1562241884) {
                if (i != -476815191) {
                    tL_inputCollectiblePhone = null;
                } else {
                    tL_inputCollectiblePhone = new TL_inputCollectibleUsername();
                }
            } else {
                tL_inputCollectiblePhone = new TL_inputCollectiblePhone();
            }
            return (InputCollectible) TLObject.TLdeserialize(InputCollectible.class, tL_inputCollectiblePhone, inputSerializedData, i, z);
        }
    }

    public static class TL_assignUsername extends TLObject {
        public static final int constructor = 1657372132;
        public int flags;
        public TLRPC.InputPeer peer;
        public String username;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return AssignUsernameResult.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1657372132);
            int i = this.flags;
            if (this.peer != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.peer.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.username);
        }
    }

    public static class TL_assignUsernameResultAssigned extends AssignUsernameResult {
        public static final int constructor = 1352137268;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1352137268);
        }
    }

    public static class TL_assignUsernameResultWallet extends AssignUsernameResult {
        public static final int constructor = -150084943;
        public long amount;
        public String nft_address;
        public byte[] payload;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.nft_address = inputSerializedData.readString(z);
            this.payload = inputSerializedData.readByteArray(z);
            this.amount = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-150084943);
            outputSerializedData.writeString(this.nft_address);
            outputSerializedData.writeByteArray(this.payload);
            outputSerializedData.writeInt64(this.amount);
        }
    }

    public static class TL_collectibleInfo extends TLObject {
        public static final int constructor = 1651093407;
        public long amount;
        public TLRPC.Peer assigned_to;
        public TLRPC.TL_shareThemeBackdropOption backdrop;
        public boolean bot_allowed;
        public long crypto_amount;
        public String crypto_currency;
        public String currency;
        public int flags;
        public boolean is_assigned_to_my_wallet;
        public String owner_address;
        public int purchase_date;
        public String url;
        public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
        public ArrayList<TLRPC.User> users = new ArrayList<>();

        public static TL_collectibleInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_collectibleInfo tL_collectibleInfo;
            if (1651093407 != i) {
                tL_collectibleInfo = null;
            } else {
                tL_collectibleInfo = new TL_collectibleInfo();
            }
            return (TL_collectibleInfo) TLObject.TLdeserialize(TL_collectibleInfo.class, tL_collectibleInfo, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.bot_allowed = TLObject.hasFlag(readInt32, 1);
            this.is_assigned_to_my_wallet = TLObject.hasFlag(this.flags, 16);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.backdrop = TLRPC.TL_shareThemeBackdropOption.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.assigned_to = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.purchase_date = inputSerializedData.readInt32(z);
            this.currency = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
            this.crypto_currency = inputSerializedData.readString(z);
            this.crypto_amount = inputSerializedData.readInt64(z);
            this.url = inputSerializedData.readString(z);
            this.chats = Vector.deserialize(inputSerializedData, new gzb((byte) 12), z);
            this.users = Vector.deserialize(inputSerializedData, new gzb((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            outputSerializedData.writeInt32(1651093407);
            boolean z3 = true;
            int flag = TLObject.setFlag(this.flags, 1, this.bot_allowed);
            this.flags = flag;
            if (this.backdrop != null) {
                z = true;
            } else {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z);
            this.flags = flag2;
            if (this.assigned_to != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z2);
            this.flags = flag3;
            if (this.owner_address == null) {
                z3 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 8, z3);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16, this.is_assigned_to_my_wallet);
            this.flags = flag5;
            outputSerializedData.writeInt32(flag5);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.backdrop.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.assigned_to.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.owner_address);
            }
            outputSerializedData.writeInt32(this.purchase_date);
            outputSerializedData.writeString(this.currency);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeString(this.crypto_currency);
            outputSerializedData.writeInt64(this.crypto_amount);
            outputSerializedData.writeString(this.url);
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class TL_getCollectibleInfo extends TLObject {
        public static final int constructor = -1105295942;
        public InputCollectible collectible;

        @Override
        public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
            return TL_collectibleInfo.TLdeserialize(inputSerializedData, i, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1105295942);
            this.collectible.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_inputCollectiblePhone extends InputCollectible {
        public static final int constructor = -1562241884;
        public String phone;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.phone = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1562241884);
            outputSerializedData.writeString(this.phone);
        }
    }

    public static class TL_inputCollectibleUsername extends InputCollectible {
        public static final int constructor = -476815191;
        public String username;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.username = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-476815191);
            outputSerializedData.writeString(this.username);
        }
    }
}
