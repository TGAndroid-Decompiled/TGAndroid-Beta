package org.telegram.tgnet.tl;

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public class TL_wallet {

    public static class WalletOnchainGiftAction extends TLObject {
        public static WalletOnchainGiftAction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject walletonchaingiftactiondelist;
            switch (i) {
                case -1710739570:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionDelist();
                    break;
                case -978823956:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferDecline();
                    break;
                case -628781360:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferExpire();
                    break;
                case -451948018:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferCreate();
                    break;
                case -187298232:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferAccept();
                    break;
                case -114117331:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionBuy();
                    break;
                case 1208637885:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionChangePrice();
                    break;
                case 1707653005:
                    walletonchaingiftactiondelist = new walletOnchainGiftActionOfferCancel();
                    break;
                default:
                    walletonchaingiftactiondelist = null;
                    break;
            }
            return (WalletOnchainGiftAction) TLObject.TLdeserialize(WalletOnchainGiftAction.class, walletonchaingiftactiondelist, inputSerializedData, i, z);
        }

        public boolean equals(Object obj) {
            if (obj != null && obj.getClass() == getClass()) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return getClass().hashCode();
        }
    }

    public static class WalletTransactionPeer extends TLObject {
        public String address;
        public long channel_id;
        public String domain;
        public long user_id;

        public static WalletTransactionPeer TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject wallettransactionpeerstaking;
            switch (i) {
                case -1619557385:
                    wallettransactionpeerstaking = new walletTransactionPeerStaking();
                    break;
                case -722833299:
                    wallettransactionpeerstaking = new walletTransactionPeerUser();
                    break;
                case -443213714:
                    wallettransactionpeerstaking = new walletTransactionPeerOnramp();
                    break;
                case -193817447:
                    wallettransactionpeerstaking = new walletTransactionPeerTelegramGift();
                    break;
                case 103596476:
                    wallettransactionpeerstaking = new walletTransactionPeerAddress();
                    break;
                case 1257549816:
                    wallettransactionpeerstaking = new walletTransactionPeerOnchainGift();
                    break;
                case 1424428081:
                    wallettransactionpeerstaking = new walletTransactionPeerChannel();
                    break;
                case 1921772890:
                    wallettransactionpeerstaking = new walletTransactionPeerUnsupported();
                    break;
                default:
                    wallettransactionpeerstaking = null;
                    break;
            }
            return (WalletTransactionPeer) TLObject.TLdeserialize(WalletTransactionPeer.class, wallettransactionpeerstaking, inputSerializedData, i, z);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof WalletTransactionPeer)) {
                return false;
            }
            WalletTransactionPeer walletTransactionPeer = (WalletTransactionPeer) obj;
            if (walletTransactionPeer instanceof walletTransactionPeerUser) {
                if (!(this instanceof walletTransactionPeerUser)) {
                    return false;
                }
                walletTransactionPeerUser wallettransactionpeeruser = (walletTransactionPeerUser) this;
                walletTransactionPeerUser wallettransactionpeeruser2 = (walletTransactionPeerUser) walletTransactionPeer;
                if (wallettransactionpeeruser.user_id != wallettransactionpeeruser2.user_id || !TextUtils.equals(wallettransactionpeeruser.address, wallettransactionpeeruser2.address)) {
                    return false;
                }
                return true;
            } else if (walletTransactionPeer instanceof walletTransactionPeerChannel) {
                if (!(this instanceof walletTransactionPeerChannel)) {
                    return false;
                }
                walletTransactionPeerChannel wallettransactionpeerchannel = (walletTransactionPeerChannel) this;
                walletTransactionPeerChannel wallettransactionpeerchannel2 = (walletTransactionPeerChannel) walletTransactionPeer;
                if (wallettransactionpeerchannel.channel_id != wallettransactionpeerchannel2.channel_id || !TextUtils.equals(wallettransactionpeerchannel.address, wallettransactionpeerchannel2.address)) {
                    return false;
                }
                return true;
            } else if (walletTransactionPeer instanceof walletTransactionPeerAddress) {
                if (!(this instanceof walletTransactionPeerAddress)) {
                    return false;
                }
                return TextUtils.equals(((walletTransactionPeerAddress) this).address, ((walletTransactionPeerAddress) walletTransactionPeer).address);
            } else if (walletTransactionPeer instanceof walletTransactionPeerTelegramGift) {
                if (!(this instanceof walletTransactionPeerTelegramGift) || ((walletTransactionPeerTelegramGift) this).own_profile != ((walletTransactionPeerTelegramGift) walletTransactionPeer).own_profile) {
                    return false;
                }
                return true;
            } else if (walletTransactionPeer instanceof walletTransactionPeerOnchainGift) {
                if (!(this instanceof walletTransactionPeerOnchainGift)) {
                    return false;
                }
                return Objects.equals(((walletTransactionPeerOnchainGift) this).action, ((walletTransactionPeerOnchainGift) walletTransactionPeer).action);
            } else if (walletTransactionPeer instanceof walletTransactionPeerStaking) {
                if (!(this instanceof walletTransactionPeerStaking)) {
                    return false;
                }
                return Objects.equals(((walletTransactionPeerStaking) this).action, ((walletTransactionPeerStaking) walletTransactionPeer).action);
            } else if (!(walletTransactionPeer instanceof walletTransactionPeerUnsupported)) {
                return false;
            } else {
                return this instanceof walletTransactionPeerUnsupported;
            }
        }
    }

    public static class card extends TLObject {
        public static final int constructor = 545746145;
        public String address;
        public long balance;
        public nftItem bg_nft_item;
        public int flags;
        public long monthly_profit;
        public long staked_balance;
        public ArrayList<tld> stickers = new ArrayList<>();

        public static card TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject card_layer239Var;
            if (i != -1898953807) {
                if (i != 545746145) {
                    card_layer239Var = null;
                } else {
                    card_layer239Var = new card();
                }
            } else {
                card_layer239Var = new card_layer239();
            }
            return (card) TLObject.TLdeserialize(card.class, card_layer239Var, inputSerializedData, i, z);
        }

        public boolean hasMonthlyProfit() {
            return TLObject.hasFlag(this.flags, 8);
        }

        public boolean hasStakedBalance() {
            return TLObject.hasFlag(this.flags, 4);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.stickers = Vector.deserialize(inputSerializedData, new rfe((byte) 22), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item = nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.address = inputSerializedData.readString(z);
            this.balance = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.staked_balance = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.monthly_profit = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(545746145);
            int i = this.flags;
            ArrayList<tld> arrayList = this.stickers;
            boolean z2 = false;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.bg_nft_item != null) {
                z2 = true;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.stickers);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeInt64(this.balance);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.staked_balance);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.monthly_profit);
            }
        }

        public void setMonthlyProfit(boolean z, long j) {
            this.flags = TLObject.setFlag(this.flags, 8, z);
            if (!z) {
                j = 0;
            }
            this.monthly_profit = j;
        }

        public void setStakedBalance(boolean z, long j) {
            this.flags = TLObject.setFlag(this.flags, 4, z);
            if (!z) {
                j = 0;
            }
            this.staked_balance = j;
        }

        public long totalBalance() {
            long j = this.balance;
            long j2 = 0;
            if (hasStakedBalance()) {
                j2 = Math.max(0L, this.staked_balance);
            }
            return j + j2;
        }
    }

    public static class card_layer239 extends card {
        public static final int constructor = -1898953807;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) & (-13);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.stickers = Vector.deserialize(inputSerializedData, new rfe((byte) 22), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item = nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            this.address = inputSerializedData.readString(z);
            this.balance = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1898953807);
            int i = this.flags;
            ArrayList<tld> arrayList = this.stickers;
            boolean z2 = false;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            if (this.bg_nft_item != null) {
                z2 = true;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2) & (-13);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            if (TLObject.hasFlag(this.flags, 1)) {
                Vector.serialize(outputSerializedData, this.stickers);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.bg_nft_item.serializeToStream(outputSerializedData);
            }
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeInt64(this.balance);
        }
    }

    public static class mnemonic_decryptedKeyPart extends TLObject {
        public static final int constructor = -1953440504;
        public byte[] share;

        public static mnemonic_decryptedKeyPart TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            mnemonic_decryptedKeyPart mnemonic_decryptedkeypart;
            if (-1953440504 != i) {
                mnemonic_decryptedkeypart = null;
            } else {
                mnemonic_decryptedkeypart = new mnemonic_decryptedKeyPart();
            }
            return (mnemonic_decryptedKeyPart) TLObject.TLdeserialize(mnemonic_decryptedKeyPart.class, mnemonic_decryptedkeypart, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.share = inputSerializedData.readByteArray(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1953440504);
            outputSerializedData.writeByteArray(this.share);
        }
    }

    public static class nftItem extends TLObject {
        public static final int constructor = 389937907;
        public String address;
        public ArrayList<xld> attributes = new ArrayList<>();
        public String collection_address;
        public z4d content_url;
        public String description;
        public d0c extra;
        public TL_stars.StarGift gift;
        public z4d image;
        public z4d image_small;
        public String index;
        public z4d lottie;
        public String name;
        public String owner_address;

        public static nftItem TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            nftItem nftitem;
            if (389937907 != i) {
                nftitem = null;
            } else {
                nftitem = new nftItem();
            }
            return (nftItem) TLObject.TLdeserialize(nftItem.class, nftitem, inputSerializedData, i, z);
        }

        public boolean isGift() {
            String str;
            String str2;
            z4d z4dVar = this.content_url;
            if (z4dVar == null || (str2 = z4dVar.url) == null || !str2.startsWith("https://nft.fragment.com/gift/")) {
                z4d z4dVar2 = this.image;
                if (z4dVar2 != null && (str = z4dVar2.url) != null && str.startsWith("https://nft.fragment.com/gift/")) {
                    return true;
                }
                return false;
            }
            return true;
        }

        public boolean isPhoneNumber() {
            String str;
            String str2;
            z4d z4dVar = this.content_url;
            if (z4dVar == null || (str2 = z4dVar.url) == null || !str2.startsWith("https://nft.fragment.com/number/")) {
                z4d z4dVar2 = this.image;
                if (z4dVar2 != null && (str = z4dVar2.url) != null && str.startsWith("https://nft.fragment.com/number/")) {
                    return true;
                }
                return false;
            }
            return true;
        }

        public boolean isUsername() {
            String str;
            String str2;
            z4d z4dVar = this.content_url;
            if (z4dVar == null || (str2 = z4dVar.url) == null || !str2.startsWith("https://nft.fragment.com/username/")) {
                z4d z4dVar2 = this.image;
                if (z4dVar2 != null && (str = z4dVar2.url) != null && str.startsWith("https://nft.fragment.com/username/")) {
                    return true;
                }
                return false;
            }
            return true;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.collection_address = inputSerializedData.readString(z);
            }
            this.address = inputSerializedData.readString(z);
            this.owner_address = inputSerializedData.readString(z);
            this.index = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 2)) {
                this.name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 4)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 8)) {
                this.image = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 16)) {
                this.image_small = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 32)) {
                this.content_url = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 64)) {
                this.lottie = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 128)) {
                this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 23), z);
            }
            if (TLObject.hasFlag(readInt32, 256)) {
                this.extra = d0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(readInt32, 512)) {
                this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
            boolean z9;
            outputSerializedData.writeInt32(389937907);
            boolean z10 = false;
            if (this.collection_address != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(0, 1, z);
            if (this.name != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag2 = TLObject.setFlag(flag, 2, z2);
            if (this.description != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z3);
            if (this.image != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            int flag4 = TLObject.setFlag(flag3, 8, z4);
            if (this.image_small != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            int flag5 = TLObject.setFlag(flag4, 16, z5);
            if (this.content_url != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            int flag6 = TLObject.setFlag(flag5, 32, z6);
            if (this.lottie != null) {
                z7 = true;
            } else {
                z7 = false;
            }
            int flag7 = TLObject.setFlag(flag6, 64, z7);
            ArrayList<xld> arrayList = this.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                z8 = true;
            } else {
                z8 = false;
            }
            int flag8 = TLObject.setFlag(flag7, 128, z8);
            if (this.extra != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            int flag9 = TLObject.setFlag(flag8, 256, z9);
            if (this.gift != null) {
                z10 = true;
            }
            int flag10 = TLObject.setFlag(flag9, 512, z10);
            outputSerializedData.writeInt32(flag10);
            if (TLObject.hasFlag(flag10, 1)) {
                outputSerializedData.writeString(this.collection_address);
            }
            outputSerializedData.writeString(this.address);
            outputSerializedData.writeString(this.owner_address);
            outputSerializedData.writeString(this.index);
            if (TLObject.hasFlag(flag10, 2)) {
                outputSerializedData.writeString(this.name);
            }
            if (TLObject.hasFlag(flag10, 4)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(flag10, 8)) {
                this.image.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag10, 16)) {
                this.image_small.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag10, 32)) {
                this.content_url.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag10, 64)) {
                this.lottie.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag10, 128)) {
                Vector.serialize(outputSerializedData, this.attributes);
            }
            if (TLObject.hasFlag(flag10, 256)) {
                this.extra.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(flag10, 512)) {
                this.gift.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class walletOnchainGiftActionBuy extends WalletOnchainGiftAction {
        public static final int constructor = -114117331;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-114117331);
        }
    }

    public static class walletOnchainGiftActionChangePrice extends WalletOnchainGiftAction {
        public static final int constructor = 1208637885;
        public int flags;
        public long new_price;
        public long old_price;

        @Override
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionChangePrice) && obj.getClass() == getClass()) {
                walletOnchainGiftActionChangePrice walletonchaingiftactionchangeprice = (walletOnchainGiftActionChangePrice) obj;
                if (hasOldPrice() == walletonchaingiftactionchangeprice.hasOldPrice() && this.old_price == walletonchaingiftactionchangeprice.old_price && this.new_price == walletonchaingiftactionchangeprice.new_price) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasOldPrice() {
            return TLObject.hasFlag(this.flags, 1);
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), Boolean.valueOf(hasOldPrice()), Long.valueOf(this.old_price), Long.valueOf(this.new_price));
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            if (TLObject.hasFlag(readInt32, 1)) {
                this.old_price = inputSerializedData.readInt64(z);
            }
            this.new_price = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1208637885);
            outputSerializedData.writeInt32(this.flags);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.old_price);
            }
            outputSerializedData.writeInt64(this.new_price);
        }
    }

    public static class walletOnchainGiftActionDelist extends WalletOnchainGiftAction {
        public static final int constructor = -1710739570;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1710739570);
        }
    }

    public static class walletOnchainGiftActionOfferAccept extends WalletOnchainGiftAction {
        public static final int constructor = -187298232;
        public boolean buyer;
        public String counterparty_address;
        public int flags;
        public String offer_address;
        public long price;
        public long service_fee;

        @Override
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferAccept) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = (walletOnchainGiftActionOfferAccept) obj;
                if (this.buyer == walletonchaingiftactionofferaccept.buyer && TextUtils.equals(this.offer_address, walletonchaingiftactionofferaccept.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionofferaccept.counterparty_address) && this.price == walletonchaingiftactionofferaccept.price && this.service_fee == walletonchaingiftactionofferaccept.service_fee) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), Boolean.valueOf(this.buyer), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.service_fee));
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.buyer = TLObject.hasFlag(readInt32, 1);
            this.offer_address = inputSerializedData.readString(z);
            this.counterparty_address = inputSerializedData.readString(z);
            this.price = inputSerializedData.readInt64(z);
            this.service_fee = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-187298232);
            int flag = TLObject.setFlag(this.flags, 1, this.buyer);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            outputSerializedData.writeString(this.counterparty_address);
            outputSerializedData.writeInt64(this.price);
            outputSerializedData.writeInt64(this.service_fee);
        }
    }

    public static class walletOnchainGiftActionOfferCancel extends WalletOnchainGiftAction {
        public static final int constructor = 1707653005;
        public String counterparty_address;
        public long fine;
        public int flags;
        public String offer_address;
        public long price;
        public long refund_amount;

        @Override
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferCancel) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = (walletOnchainGiftActionOfferCancel) obj;
                if (this.flags == walletonchaingiftactionoffercancel.flags && TextUtils.equals(this.offer_address, walletonchaingiftactionoffercancel.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionoffercancel.counterparty_address) && this.price == walletonchaingiftactionoffercancel.price && this.refund_amount == walletonchaingiftactionoffercancel.refund_amount && this.fine == walletonchaingiftactionoffercancel.fine) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.refund_amount), Long.valueOf(this.fine));
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.price = inputSerializedData.readInt64(z);
            }
            this.refund_amount = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.fine = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1707653005);
            int i = this.flags;
            if (this.counterparty_address != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.price);
            }
            outputSerializedData.writeInt64(this.refund_amount);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.fine);
            }
        }
    }

    public static class walletOnchainGiftActionOfferCreate extends WalletOnchainGiftAction {
        public static final int constructor = -451948018;
        public long amount;
        public String counterparty_address;
        public int expires_at;
        public int flags;
        public String offer_address;
        public long price;
        public long service_fee;

        @Override
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferCreate) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferCreate walletonchaingiftactionoffercreate = (walletOnchainGiftActionOfferCreate) obj;
                if (TextUtils.equals(this.offer_address, walletonchaingiftactionoffercreate.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionoffercreate.counterparty_address) && this.price == walletonchaingiftactionoffercreate.price && this.amount == walletonchaingiftactionoffercreate.amount && this.service_fee == walletonchaingiftactionoffercreate.service_fee && this.expires_at == walletonchaingiftactionoffercreate.expires_at) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.amount), Long.valueOf(this.service_fee), Integer.valueOf(this.expires_at));
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            this.price = inputSerializedData.readInt64(z);
            this.amount = inputSerializedData.readInt64(z);
            this.service_fee = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.expires_at = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-451948018);
            int i = this.flags;
            if (this.counterparty_address != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            outputSerializedData.writeInt64(this.price);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeInt64(this.service_fee);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.expires_at);
            }
        }
    }

    public static class walletOnchainGiftActionOfferDecline extends WalletOnchainGiftAction {
        public static final int constructor = -978823956;
        public String counterparty_address;
        public int flags;
        public String offer_address;
        public long price;
        public long refund_amount;

        @Override
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferDecline) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferDecline walletonchaingiftactionofferdecline = (walletOnchainGiftActionOfferDecline) obj;
                if (TextUtils.equals(this.offer_address, walletonchaingiftactionofferdecline.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionofferdecline.counterparty_address) && this.price == walletonchaingiftactionofferdecline.price && this.refund_amount == walletonchaingiftactionofferdecline.refund_amount) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.refund_amount));
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.price = inputSerializedData.readInt64(z);
            }
            this.refund_amount = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-978823956);
            int i = this.flags;
            if (this.counterparty_address != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.price);
            }
            outputSerializedData.writeInt64(this.refund_amount);
        }
    }

    public static class walletOnchainGiftActionOfferExpire extends WalletOnchainGiftAction {
        public static final int constructor = -628781360;
        public String counterparty_address;
        public int flags;
        public String offer_address;
        public long price;
        public long refund_amount;

        @Override
        public boolean equals(Object obj) {
            if ((obj instanceof walletOnchainGiftActionOfferExpire) && obj.getClass() == getClass()) {
                walletOnchainGiftActionOfferExpire walletonchaingiftactionofferexpire = (walletOnchainGiftActionOfferExpire) obj;
                if (TextUtils.equals(this.offer_address, walletonchaingiftactionofferexpire.offer_address) && TextUtils.equals(this.counterparty_address, walletonchaingiftactionofferexpire.counterparty_address) && this.price == walletonchaingiftactionofferexpire.price && this.refund_amount == walletonchaingiftactionofferexpire.refund_amount) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), this.offer_address, this.counterparty_address, Long.valueOf(this.price), Long.valueOf(this.refund_amount));
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.offer_address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.counterparty_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.price = inputSerializedData.readInt64(z);
            }
            this.refund_amount = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-628781360);
            int i = this.flags;
            if (this.counterparty_address != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.offer_address);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.counterparty_address);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt64(this.price);
            }
            outputSerializedData.writeInt64(this.refund_amount);
        }
    }

    public static class walletStakingInfo extends TLObject {
        public static final int constructor = -653652662;
        public double apr;
        public long available;
        public long daily_profit;
        public boolean deposits_closed;
        public long earned_total;
        public int flags;
        public boolean halted;
        public long monthly_profit;
        public long pending_ton;
        public int round_closes_at;
        public long staked;

        public static walletStakingInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject walletstakinginfo;
            if (i != -653652662) {
                if (i != 2012441587) {
                    walletstakinginfo = null;
                } else {
                    walletstakinginfo = new walletStakingInfo_layer237();
                }
            } else {
                walletstakinginfo = new walletStakingInfo();
            }
            return (walletStakingInfo) TLObject.TLdeserialize(walletStakingInfo.class, walletstakinginfo, inputSerializedData, i, z);
        }

        public boolean hasDailyProfit() {
            return TLObject.hasFlag(this.flags, 4);
        }

        public boolean hasEarnedTotal() {
            return TLObject.hasFlag(this.flags, 16);
        }

        public boolean hasMonthlyProfit() {
            return TLObject.hasFlag(this.flags, 8);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.halted = TLObject.hasFlag(readInt32, 1);
            this.deposits_closed = TLObject.hasFlag(this.flags, 2);
            this.apr = inputSerializedData.readDouble(z);
            this.staked = inputSerializedData.readInt64(z);
            this.available = inputSerializedData.readInt64(z);
            this.pending_ton = inputSerializedData.readInt64(z);
            this.round_closes_at = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.daily_profit = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.monthly_profit = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.earned_total = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-653652662);
            int flag = TLObject.setFlag(this.flags, 1, this.halted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.deposits_closed);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeDouble(this.apr);
            outputSerializedData.writeInt64(this.staked);
            outputSerializedData.writeInt64(this.available);
            outputSerializedData.writeInt64(this.pending_ton);
            outputSerializedData.writeInt32(this.round_closes_at);
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeInt64(this.daily_profit);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.monthly_profit);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.earned_total);
            }
        }
    }

    public static class walletStakingInfo_layer237 extends walletStakingInfo {
        public static final int constructor = 2012441587;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z) & (-29);
            this.flags = readInt32;
            this.halted = TLObject.hasFlag(readInt32, 1);
            this.deposits_closed = TLObject.hasFlag(this.flags, 2);
            this.apr = inputSerializedData.readDouble(z);
            this.staked = inputSerializedData.readInt64(z);
            this.available = inputSerializedData.readInt64(z);
            this.pending_ton = inputSerializedData.readInt64(z);
            this.round_closes_at = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2012441587);
            int flag = TLObject.setFlag(this.flags, 1, this.halted);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.deposits_closed) & (-29);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
            outputSerializedData.writeDouble(this.apr);
            outputSerializedData.writeInt64(this.staked);
            outputSerializedData.writeInt64(this.available);
            outputSerializedData.writeInt64(this.pending_ton);
            outputSerializedData.writeInt32(this.round_closes_at);
        }
    }

    public static class walletTransaction extends TLObject {
        public static final int constructor = -1792163517;
        public long amount;
        public String comment;
        public boolean comment_encrypted;
        public boolean comment_encrypted_preparing;
        public int date;
        public boolean failed;
        public long fee;
        public boolean feeUnknown;
        public boolean gasless;
        public String gaslessMessageBodyHash;
        public String id;
        public boolean incoming;
        public boolean key_change;
        public int localMessageId;
        public String messageHash;
        public nftItem nft;
        public String normalMessageBodyHash;
        public String operationId;
        public WalletTransactionPeer peer;
        public boolean pending;
        public WalletEngine2.SendPhase phase;
        public boolean preview;
        public long random_id;
        public boolean suspected_spam;
        public String traceFeesNanograms;
        public boolean traceIncomplete;
        public boolean traceSucceeded;
        public String tx_hash;
        public long validUntil;

        public static walletTransaction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            walletTransaction wallettransaction;
            if (-1792163517 != i) {
                wallettransaction = null;
            } else {
                wallettransaction = new walletTransaction();
            }
            return (walletTransaction) TLObject.TLdeserialize(walletTransaction.class, wallettransaction, inputSerializedData, i, z);
        }

        private static boolean peerEquals(WalletTransactionPeer walletTransactionPeer, WalletTransactionPeer walletTransactionPeer2) {
            if (walletTransactionPeer != walletTransactionPeer2) {
                if (walletTransactionPeer == null || walletTransactionPeer2 == null || !walletTransactionPeer.equals(walletTransactionPeer2)) {
                    return false;
                }
                return true;
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof walletTransaction)) {
                return false;
            }
            walletTransaction wallettransaction = (walletTransaction) obj;
            if (TextUtils.equals(this.id, wallettransaction.id) && this.incoming == wallettransaction.incoming && this.pending == wallettransaction.pending && this.key_change == wallettransaction.key_change && this.failed == wallettransaction.failed && this.amount == wallettransaction.amount && this.fee == wallettransaction.fee && this.date == wallettransaction.date && peerEquals(this.peer, wallettransaction.peer) && this.comment_encrypted == wallettransaction.comment_encrypted && this.comment_encrypted_preparing == wallettransaction.comment_encrypted_preparing && TextUtils.equals(this.comment, wallettransaction.comment) && TextUtils.equals(this.tx_hash, wallettransaction.tx_hash) && Objects.equals(this.nft, wallettransaction.nft) && this.preview == wallettransaction.preview && this.feeUnknown == wallettransaction.feeUnknown && Objects.equals(this.traceFeesNanograms, wallettransaction.traceFeesNanograms) && this.validUntil == wallettransaction.validUntil && this.traceSucceeded == wallettransaction.traceSucceeded && this.traceIncomplete == wallettransaction.traceIncomplete && Objects.equals(this.operationId, wallettransaction.operationId) && Objects.equals(this.messageHash, wallettransaction.messageHash) && this.phase == wallettransaction.phase) {
                return true;
            }
            return false;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.incoming = TLObject.hasFlag(readInt32, 1);
            this.gasless = TLObject.hasFlag(readInt32, 2);
            this.failed = TLObject.hasFlag(readInt32, 4);
            this.key_change = TLObject.hasFlag(readInt32, 32);
            this.comment_encrypted = TLObject.hasFlag(readInt32, 64);
            this.suspected_spam = TLObject.hasFlag(readInt32, 256);
            this.id = inputSerializedData.readString(z);
            this.amount = inputSerializedData.readInt64(z);
            this.fee = inputSerializedData.readInt64(z);
            this.date = inputSerializedData.readInt32(z);
            this.peer = WalletTransactionPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(readInt32, 8)) {
                this.comment = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 16)) {
                this.tx_hash = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(readInt32, 128)) {
                this.nft = nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            boolean z2;
            outputSerializedData.writeInt32(-1792163517);
            boolean z3 = false;
            int flag = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(0, 1, this.incoming), 2, this.gasless), 4, this.failed);
            if (this.comment != null) {
                z = true;
            } else {
                z = false;
            }
            int flag2 = TLObject.setFlag(flag, 8, z);
            if (this.tx_hash != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            int flag3 = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(flag2, 16, z2), 32, this.key_change), 64, this.comment_encrypted);
            if (this.nft != null) {
                z3 = true;
            }
            int flag4 = TLObject.setFlag(TLObject.setFlag(flag3, 128, z3), 256, this.suspected_spam);
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeInt64(this.fee);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(flag4, 8)) {
                outputSerializedData.writeString(this.comment);
            }
            if (TLObject.hasFlag(flag4, 16)) {
                outputSerializedData.writeString(this.tx_hash);
            }
            if (TLObject.hasFlag(flag4, 128)) {
                this.nft.serializeToStream(outputSerializedData);
            }
        }

        public boolean set(walletTransaction wallettransaction) {
            if (this.incoming == wallettransaction.incoming && this.pending == wallettransaction.pending && this.key_change == wallettransaction.key_change && this.failed == wallettransaction.failed && this.amount == wallettransaction.amount && this.fee == wallettransaction.fee && this.date == wallettransaction.date && peerEquals(this.peer, wallettransaction.peer) && this.comment_encrypted == wallettransaction.comment_encrypted && this.suspected_spam == wallettransaction.suspected_spam && this.comment_encrypted_preparing == wallettransaction.comment_encrypted_preparing && TextUtils.equals(this.comment, wallettransaction.comment) && TextUtils.equals(this.tx_hash, wallettransaction.tx_hash) && Objects.equals(this.nft, wallettransaction.nft) && this.preview == wallettransaction.preview && this.feeUnknown == wallettransaction.feeUnknown && TextUtils.equals(this.traceFeesNanograms, wallettransaction.traceFeesNanograms) && this.validUntil == wallettransaction.validUntil && this.traceSucceeded == wallettransaction.traceSucceeded && this.traceIncomplete == wallettransaction.traceIncomplete && TextUtils.equals(this.operationId, wallettransaction.operationId) && TextUtils.equals(this.messageHash, wallettransaction.messageHash) && this.phase == wallettransaction.phase) {
                return false;
            }
            this.incoming = wallettransaction.incoming;
            this.pending = wallettransaction.pending;
            this.key_change = wallettransaction.key_change;
            this.failed = wallettransaction.failed;
            this.amount = wallettransaction.amount;
            this.fee = wallettransaction.fee;
            this.date = wallettransaction.date;
            this.peer = wallettransaction.peer;
            this.comment_encrypted = wallettransaction.comment_encrypted;
            this.suspected_spam = wallettransaction.suspected_spam;
            this.comment_encrypted_preparing = wallettransaction.comment_encrypted_preparing;
            this.comment = wallettransaction.comment;
            this.tx_hash = wallettransaction.tx_hash;
            this.nft = wallettransaction.nft;
            this.preview = wallettransaction.preview;
            this.feeUnknown = wallettransaction.feeUnknown;
            this.traceFeesNanograms = wallettransaction.traceFeesNanograms;
            this.validUntil = wallettransaction.validUntil;
            this.traceSucceeded = wallettransaction.traceSucceeded;
            this.traceIncomplete = wallettransaction.traceIncomplete;
            this.operationId = wallettransaction.operationId;
            this.messageHash = wallettransaction.messageHash;
            this.phase = wallettransaction.phase;
            return true;
        }
    }

    public static class walletTransactionPeerAddress extends WalletTransactionPeer {
        public static final int constructor = 103596476;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(103596476);
            if (this.domain != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(0, 1, z);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
        }
    }

    public static class walletTransactionPeerChannel extends WalletTransactionPeer {
        public static final int constructor = 1424428081;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.channel_id = inputSerializedData.readInt64(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1424428081);
            if (this.domain != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(0, 1, z);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.channel_id);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
        }
    }

    public static class walletTransactionPeerOnchainGift extends WalletTransactionPeer {
        public static final int constructor = 1257549816;
        public WalletOnchainGiftAction action;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            WalletOnchainGiftAction TLdeserialize = WalletOnchainGiftAction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.action = TLdeserialize;
            this.address = w38.a(TLdeserialize);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1257549816);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    public static class walletTransactionPeerOnramp extends WalletTransactionPeer {
        public static final int constructor = -443213714;
        public String provider_name;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
            this.provider_name = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-443213714);
            if (this.domain != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(0, 1, z);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
            outputSerializedData.writeString(this.provider_name);
        }
    }

    public static class walletTransactionPeerStaking extends WalletTransactionPeer {
        public static final int constructor = -1619557385;
        public t4d action;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            t4d t4dVar;
            int readInt32 = inputSerializedData.readInt32(z);
            if (readInt32 != 253279603) {
                if (readInt32 != 887385256) {
                    if (readInt32 != 1438248251) {
                        t4dVar = null;
                    } else {
                        t4dVar = t4d.walletStakingActionDeposit;
                    }
                } else {
                    t4dVar = t4d.walletStakingActionWithdrawPending;
                }
            } else {
                t4dVar = t4d.walletStakingActionWithdraw;
            }
            if (t4dVar == null) {
                TLParseException.doThrowOrLog(inputSerializedData, "WalletStakingAction", readInt32, z);
            }
            this.action = t4dVar;
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1619557385);
            this.action.serializeToStream(outputSerializedData);
        }
    }

    public static class walletTransactionPeerTelegramGift extends WalletTransactionPeer {
        public static final int constructor = -193817447;
        public boolean own_profile;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.own_profile = TLObject.hasFlag(inputSerializedData.readInt32(z), 1);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-193817447);
            outputSerializedData.writeInt32(TLObject.setFlag(0, 1, this.own_profile));
        }
    }

    public static class walletTransactionPeerUser extends WalletTransactionPeer {
        public static final int constructor = -722833299;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.user_id = inputSerializedData.readInt64(z);
            this.address = inputSerializedData.readString(z);
            if (TLObject.hasFlag(readInt32, 1)) {
                this.domain = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-722833299);
            if (this.domain != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(0, 1, z);
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.user_id);
            outputSerializedData.writeString(this.address);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.domain);
            }
        }
    }

    public static class walletTransactionPeerUnsupported extends WalletTransactionPeer {
        public static final int constructor = 1921772890;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1921772890);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
        }
    }
}
