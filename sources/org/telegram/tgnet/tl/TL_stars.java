package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_stars {

    public static class PaidReactionPrivacy extends TLObject {
        public g8c peer;

        public static PaidReactionPrivacy TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject paidreactionprivacypeer;
            if (i != -596837136) {
                if (i != 520887001) {
                    if (i != 543872158) {
                        paidreactionprivacypeer = null;
                    } else {
                        paidreactionprivacypeer = new paidReactionPrivacyDefault();
                    }
                } else {
                    paidreactionprivacypeer = new paidReactionPrivacyAnonymous();
                }
            } else {
                paidreactionprivacypeer = new paidReactionPrivacyPeer();
            }
            return (PaidReactionPrivacy) TLObject.TLdeserialize(PaidReactionPrivacy.class, paidreactionprivacypeer, inputSerializedData, i, z);
        }

        public long getDialogId() {
            if (this instanceof paidReactionPrivacyDefault) {
                return 0L;
            }
            if (this instanceof paidReactionPrivacyAnonymous) {
                return 2666000L;
            }
            if (!(this instanceof paidReactionPrivacyPeer)) {
                return 0L;
            }
            return gj3.m(this.peer);
        }
    }

    public static class StarGift extends TLObject {
        public ArrayList<xrc> attributes = new ArrayList<>();
        public boolean auction;
        public String auction_slug;
        public int auction_start_date;
        public int availability_issued;
        public int availability_remains;
        public long availability_resale;
        public int availability_total;
        public zsc background;
        public boolean birthday;
        public boolean burned;
        public boolean can_upgrade;
        public long convert_stars;
        public int craft_chance_permille;
        public boolean crafted;
        public int fee_bps;
        public int first_sale_date;
        public boolean fixed_sale;
        public int flags;
        public String gift_address;
        public long gift_id;
        public int gifts_per_round;
        public ukc host_id;
        public long id;
        public boolean is_new;
        public int last_sale_date;
        public boolean limited;
        public boolean limited_per_user;
        public int locked_until_date;
        public boolean my_sale;
        public int num;
        public long offer_min_amount;
        public int offer_min_stars;
        public boolean onchain_sale;
        public String owner_address;
        public ukc owner_id;
        public String owner_name;
        public TLRPC.PeerColor peer_color;
        public boolean peer_color_available;
        public int per_user_remains;
        public int per_user_total;
        public ukc released_by;
        public boolean require_premium;
        public boolean resale_ton_only;
        public ArrayList<StarsAmount> resell_amount;
        public long resell_min_stars;
        public String slug;
        public boolean sold_out;
        public long stars;
        public TLRPC.Document sticker;
        public boolean theme_available;
        public ukc theme_peer;
        public String title;
        public long upgrade_stars;
        public int upgrade_variants;
        public long value_amount;
        public String value_currency;
        public long value_usd_amount;
        public long value_week_ago_usd_amount;

        public static StarGift TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (StarGift) TLObject.TLdeserialize(StarGift.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static StarGift fromConstructor(int i) {
            switch (i) {
                case -2136190013:
                    return new TL_starGift_layer217();
                case -2047825459:
                    return new TL_starGiftUnique_layer233();
                case -2027863662:
                    return new TL_starGiftUnique_layer238();
                case -1365150482:
                    return new TL_starGift_layer190();
                case -1329630181:
                    return new TL_starGiftUnique_layer219();
                case -970274264:
                    return new TL_starGift_layer206();
                case -957108301:
                    return new TL_starGiftUnique();
                case -218202550:
                    return new TL_starGiftUnique_layer198();
                case -164136786:
                    return new TL_starGiftUnique_layer210();
                case 12386139:
                    return new TL_starGift_layer212();
                case 46953416:
                    return new TL_starGift_layer202();
                case 463097215:
                    return new TL_starGift_layer219();
                case 468707429:
                    return new TL_starGiftUnique_layer214();
                case 648369470:
                    return new TL_starGiftUnique_layer213();
                case 825922887:
                    return new TL_starGift();
                case 880997154:
                    return new TL_starGiftUnique_layer197();
                case 973640632:
                    return new TL_starGiftUnique_layer215();
                case 975654224:
                    return new TL_starGiftUnique_layer211();
                case 1237678029:
                    return new TL_starGift_layer195();
                case 1413083032:
                    return new TL_starGiftUnique_layer234_old();
                case 1453155529:
                    return new TL_starGiftUnique_layer221();
                case 1549979985:
                    return new TL_starGiftUnique_layer202();
                case 1678891913:
                    return new TL_starGiftUnique_layer206();
                case 1779697613:
                    return new TL_starGiftUnique_layer196();
                case 2139438098:
                    return new TL_starGift_layer209();
                default:
                    return null;
            }
        }

        public TLRPC.Document getDocument() {
            TLRPC.Document document = this.sticker;
            if (document != null) {
                return document;
            }
            ArrayList<xrc> arrayList = this.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                xrc xrcVar = arrayList.get(i);
                i++;
                xrc xrcVar2 = xrcVar;
                if (xrcVar2 instanceof lsc) {
                    return ((lsc) xrcVar2).document;
                }
            }
            return null;
        }

        public uk getResellAmount(vk vkVar) {
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<StarsAmount> arrayList2 = this.resell_amount;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    StarsAmount starsAmount = arrayList2.get(i);
                    i++;
                    StarsAmount starsAmount2 = starsAmount;
                    if (starsAmount2.getCurrency() == vkVar) {
                        return uk.m(starsAmount2);
                    }
                }
                return uk.j(0L, vkVar);
            }
            return uk.j(0L, vkVar);
        }

        @Deprecated
        public long getResellStars() {
            uk resellAmount = getResellAmount(vk.a);
            if (resellAmount != null) {
                return resellAmount.a();
            }
            return 0L;
        }
    }

    public static abstract class StarsAmount extends TLObject {
        public long amount;
        public int nanos;

        public static StarsAmount TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TLObject tL_starsAmount;
            if (i != -1145654109) {
                if (i != 1957618656) {
                    tL_starsAmount = null;
                } else {
                    tL_starsAmount = new TL_starsTonAmount();
                }
            } else {
                tL_starsAmount = new TL_starsAmount();
            }
            return (StarsAmount) TLObject.TLdeserialize(StarsAmount.class, tL_starsAmount, inputSerializedData, i, z);
        }

        public static StarsAmount ofStars(long j) {
            TL_starsAmount tL_starsAmount = new TL_starsAmount();
            tL_starsAmount.amount = j;
            return tL_starsAmount;
        }

        public boolean equals(StarsAmount starsAmount) {
            if (starsAmount == null || this.amount != starsAmount.amount || this.nanos != starsAmount.nanos) {
                return false;
            }
            return true;
        }

        public abstract vk getCurrency();

        public boolean negative() {
            long j = this.amount;
            if (j == 0) {
                if (this.nanos >= 0) {
                    return false;
                }
                return true;
            } else if (j >= 0) {
                return false;
            } else {
                return true;
            }
        }

        public boolean positive() {
            long j = this.amount;
            if (j == 0) {
                if (this.nanos <= 0) {
                    return false;
                }
                return true;
            } else if (j <= 0) {
                return false;
            } else {
                return true;
            }
        }

        public double toDouble() {
            return (this.nanos / 1.0E9d) + this.amount;
        }
    }

    public static class StarsTransaction extends TLObject {
        public int ads_proceeds_from_date;
        public int ads_proceeds_to_date;
        public byte[] bot_payload;
        public boolean business_transfer;
        public int date;
        public String description;
        public boolean failed;
        public int flags;
        public boolean floodskip;
        public int floodskip_number;
        public boolean gift;
        public int giveaway_post_id;
        public String id;
        public int msg_id;
        public boolean offer;
        public boolean paid_message;
        public int paid_messages;
        public ntc peer;
        public boolean pending;
        public boolean phonegroup_message;
        public z4d photo;
        public boolean posts_search;
        public boolean premium_gift;
        public int premium_gift_months;
        public boolean reaction;
        public ukc received_by;
        public boolean refund;
        public ukc sent_by;
        public StarGift stargift;
        public boolean stargift_auction_bid;
        public boolean stargift_drop_original_details;
        public boolean stargift_prepaid_upgrade;
        public boolean stargift_resale;
        public boolean stargift_upgrade;
        public StarsAmount starref_amount;
        public int starref_commission_permille;
        public ukc starref_peer;
        public int story_id;
        public boolean subscription;
        public int subscription_period;
        public String title;
        public int transaction_date;
        public String transaction_url;
        public StarsAmount amount = StarsAmount.ofStars(0);
        public ArrayList<whc> extended_media = new ArrayList<>();

        public static StarsTransaction TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (StarsTransaction) TLObject.TLdeserialize(StarsTransaction.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static StarsTransaction fromConstructor(int i) {
            switch (i) {
                case -1549805238:
                    return new TL_starsTransaction_layer205();
                case -1442789224:
                    return new TL_starsTransaction_layer182();
                case -865044046:
                    return new TL_starsTransaction_layer181();
                case -321582812:
                    return new TL_starsTransaction_layer199_2();
                case -294313259:
                    return new TL_starsTransaction_layer188();
                case 178185410:
                    return new TL_starsTransaction_layer191();
                case 325426864:
                    return new TL_starsTransaction_layer239();
                case 766853519:
                    return new TL_starsTransaction_layer185();
                case 903148150:
                    return new TL_starsTransaction_layer194();
                case 1093423351:
                    return new TL_starsTransaction();
                case 1127934763:
                    return new TL_starsTransaction_layer186();
                case 1692387622:
                    return new TL_starsTransaction_layer199();
                default:
                    return null;
            }
        }
    }

    public static class TL_payments_starsStatus_layer194 extends bjd {
        public static final int constructor = -1141231252;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.balance = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            if (TLObject.hasFlag(this.flags, 2)) {
                this.subscriptions = Vector.deserialize(inputSerializedData, new rfe((byte) 10), z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.subscriptions_next_offset = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.subscriptions_missing_balance = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.history = Vector.deserialize(inputSerializedData, new rfe((byte) 11), z);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                this.next_offset = inputSerializedData.readString(z);
            }
            this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
            this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1141231252);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.balance.amount);
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.subscriptions);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.subscriptions_next_offset);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.subscriptions_missing_balance);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                Vector.serialize(outputSerializedData, this.history);
            }
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.next_offset);
            }
            Vector.serialize(outputSerializedData, this.chats);
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class TL_savedStarGift_layer221_2 extends woc {
        public static final int constructor = 949728281;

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
            this.gift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
                inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(949728281);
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
                outputSerializedData.writeInt32(0);
            }
        }
    }

    public static class TL_starGift extends StarGift {
        public static final int constructor = 825922887;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            TLObject tLObject;
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.can_upgrade = TLObject.hasFlag(this.flags, 8);
            this.require_premium = TLObject.hasFlag(this.flags, 128);
            this.limited_per_user = TLObject.hasFlag(this.flags, 256);
            this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
            this.auction = TLObject.hasFlag(this.flags, 2048);
            this.is_new = TLObject.hasFlag(this.flags, 16384);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.availability_resale = inputSerializedData.readInt64(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_min_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.per_user_total = inputSerializedData.readInt32(z);
                this.per_user_remains = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.locked_until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.auction_slug = inputSerializedData.readString(z);
                this.gifts_per_round = inputSerializedData.readInt32(z);
                this.auction_start_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.upgrade_variants = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                int readInt322 = inputSerializedData.readInt32(z);
                if (-1342872680 != readInt322) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                this.background = (zsc) TLObject.TLdeserialize("starGiftBackground", tLObject, inputSerializedData, readInt322, z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(825922887);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.can_upgrade);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 128, this.require_premium);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 256, this.limited_per_user);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 1024, this.peer_color_available);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 2048, this.auction);
            this.flags = flag8;
            if (this.background != null) {
                z = true;
            } else {
                z = false;
            }
            int flag9 = TLObject.setFlag(flag8, 8192, z);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 16384, this.is_new);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.availability_resale);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.resell_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.per_user_total);
                outputSerializedData.writeInt32(this.per_user_remains);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.locked_until_date);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.auction_slug);
                outputSerializedData.writeInt32(this.gifts_per_round);
                outputSerializedData.writeInt32(this.auction_start_date);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.upgrade_variants);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.background.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starGiftUnique extends StarGift {
        public static final int constructor = -957108301;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.burned = TLObject.hasFlag(this.flags, 16384);
            this.crafted = TLObject.hasFlag(this.flags, 32768);
            this.onchain_sale = TLObject.hasFlag(this.flags, 131072);
            this.fixed_sale = TLObject.hasFlag(this.flags, 524288);
            this.my_sale = TLObject.hasFlag(this.flags, 2097152);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.offer_min_amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.fee_bps = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
                this.value_usd_amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.offer_min_stars = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.craft_chance_permille = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                this.value_week_ago_usd_amount = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-957108301);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.burned);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.crafted);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 131072, this.onchain_sale);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 524288, this.fixed_sale);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 2097152, this.my_sale);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt64(this.offer_min_amount);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                outputSerializedData.writeInt32(this.fee_bps);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
                outputSerializedData.writeInt64(this.value_usd_amount);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.offer_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.craft_chance_permille);
            }
            if (TLObject.hasFlag(this.flags, 4194304)) {
                outputSerializedData.writeInt64(this.value_week_ago_usd_amount);
            }
        }
    }

    public static class TL_starGiftUnique_layer196 extends TL_starGiftUnique {
        public static final int constructor = 1779697613;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            this.owner_id = tLObject;
            tLObject.user_id = inputSerializedData.readInt64(z);
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1779697613);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeInt32(this.num);
            outputSerializedData.writeInt64(this.owner_id.user_id);
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
        }
    }

    public static class TL_starGiftUnique_layer197 extends TL_starGiftUnique {
        public static final int constructor = 880997154;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                ?? tLObject = new TLObject();
                this.owner_id = tLObject;
                tLObject.user_id = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(880997154);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt64(this.owner_id.user_id);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
        }
    }

    public static class TL_starGiftUnique_layer198 extends TL_starGiftUnique {
        public static final int constructor = -218202550;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-218202550);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
        }
    }

    public static class TL_starGiftUnique_layer202 extends TL_starGiftUnique {
        public static final int constructor = 1549979985;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1549979985);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
        }
    }

    public static class TL_starGiftUnique_layer206 extends TL_starGiftUnique {
        public static final int constructor = 1678891913;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                ArrayList<StarsAmount> arrayList = new ArrayList<>();
                this.resell_amount = arrayList;
                arrayList.add(StarsAmount.ofStars(inputSerializedData.readInt64(z)));
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1678891913);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(getResellStars());
            }
        }
    }

    public static class TL_starGiftUnique_layer210 extends TL_starGiftUnique {
        public static final int constructor = -164136786;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                ArrayList<StarsAmount> arrayList = new ArrayList<>();
                this.resell_amount = arrayList;
                arrayList.add(StarsAmount.ofStars(inputSerializedData.readInt64(z)));
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-164136786);
            int flag = TLObject.setFlag(this.flags, 64, this.require_premium);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(getResellStars());
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starGiftUnique_layer211 extends TL_starGiftUnique {
        public static final int constructor = 975654224;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(975654224);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starGiftUnique_layer213 extends TL_starGiftUnique {
        public static final int constructor = 648369470;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(648369470);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
            }
        }
    }

    public static class TL_starGiftUnique_layer214 extends TL_starGiftUnique {
        public static final int constructor = 468707429;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(468707429);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starGiftUnique_layer215 extends TL_starGiftUnique {
        public static final int constructor = 973640632;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(973640632);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starGiftUnique_layer219 extends TL_starGiftUnique {
        public static final int constructor = -1329630181;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-1329630181);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starGiftUnique_layer221 extends TL_starGiftUnique {
        public static final int constructor = 1453155529;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
                this.value_usd_amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.offer_min_stars = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1453155529);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
                outputSerializedData.writeInt64(this.value_usd_amount);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.offer_min_stars);
            }
        }
    }

    public static class TL_starGiftUnique_layer233 extends TL_starGiftUnique {
        public static final int constructor = -2047825459;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.burned = TLObject.hasFlag(this.flags, 16384);
            this.crafted = TLObject.hasFlag(this.flags, 32768);
            this.onchain_sale = TLObject.hasFlag(this.flags, 131072);
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
                this.value_usd_amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.offer_min_stars = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.craft_chance_permille = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-2047825459);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.burned);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.crafted);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 131072, this.onchain_sale);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
                outputSerializedData.writeInt64(this.value_usd_amount);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.offer_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.craft_chance_permille);
            }
        }
    }

    public static class TL_starGiftUnique_layer234_old extends TL_starGiftUnique {
        public static final int constructor = 1413083032;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.burned = TLObject.hasFlag(this.flags, 16384);
            this.crafted = TLObject.hasFlag(this.flags, 32768);
            this.onchain_sale = TLObject.hasFlag(this.flags, 131072);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.offer_min_amount = inputSerializedData.readInt64(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
                this.value_usd_amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.offer_min_stars = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.craft_chance_permille = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(1413083032);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.burned);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.crafted);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 131072, this.onchain_sale);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt64(this.offer_min_amount);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
                outputSerializedData.writeInt64(this.value_usd_amount);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.offer_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.craft_chance_permille);
            }
        }
    }

    public static class TL_starGiftUnique_layer238 extends TL_starGiftUnique {
        public static final int constructor = -2027863662;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.require_premium = TLObject.hasFlag(readInt32, 64);
            this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
            this.theme_available = TLObject.hasFlag(this.flags, 512);
            this.burned = TLObject.hasFlag(this.flags, 16384);
            this.crafted = TLObject.hasFlag(this.flags, 32768);
            this.onchain_sale = TLObject.hasFlag(this.flags, 131072);
            this.fixed_sale = TLObject.hasFlag(this.flags, 524288);
            this.my_sale = TLObject.hasFlag(this.flags, 2097152);
            if (TLObject.hasFlag(this.flags, 262144)) {
                this.offer_min_amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.fee_bps = inputSerializedData.readInt32(z);
            }
            this.id = inputSerializedData.readInt64(z);
            this.gift_id = inputSerializedData.readInt64(z);
            this.title = inputSerializedData.readString(z);
            this.slug = inputSerializedData.readString(z);
            this.num = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.owner_name = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.owner_address = inputSerializedData.readString(z);
            }
            this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
            this.availability_issued = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 8)) {
                this.gift_address = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_amount = Vector.deserialize(inputSerializedData, new rfe((byte) 13), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.value_amount = inputSerializedData.readInt64(z);
                this.value_currency = inputSerializedData.readString(z);
                this.value_usd_amount = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.offer_min_stars = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.craft_chance_permille = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-2027863662);
            int i = this.flags;
            ArrayList<StarsAmount> arrayList = this.resell_amount;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 16, z);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 16384, this.burned);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 32768, this.crafted);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 131072, this.onchain_sale);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 524288, this.fixed_sale);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 2097152, this.my_sale);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            if (TLObject.hasFlag(this.flags, 262144)) {
                outputSerializedData.writeInt64(this.offer_min_amount);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                outputSerializedData.writeInt32(this.fee_bps);
            }
            outputSerializedData.writeInt64(this.id);
            outputSerializedData.writeInt64(this.gift_id);
            outputSerializedData.writeString(this.title);
            outputSerializedData.writeString(this.slug);
            outputSerializedData.writeInt32(this.num);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.owner_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.owner_name);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                outputSerializedData.writeString(this.owner_address);
            }
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt32(this.availability_issued);
            outputSerializedData.writeInt32(this.availability_total);
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeString(this.gift_address);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                Vector.serialize(outputSerializedData, this.resell_amount);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt64(this.value_amount);
                outputSerializedData.writeString(this.value_currency);
                outputSerializedData.writeInt64(this.value_usd_amount);
            }
            if (TLObject.hasFlag(this.flags, 1024)) {
                this.theme_peer.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.peer_color.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.host_id.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.offer_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.craft_chance_permille);
            }
        }
    }

    public static class TL_starGift_layer190 extends TL_starGift {
        public static final int constructor = -1365150482;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            boolean z2 = true;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            this.sold_out = (!this.limited || this.availability_remains > 0) ? false : false;
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1365150482);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            outputSerializedData.writeInt64(this.convert_stars);
        }
    }

    public static class TL_starGift_layer195 extends TL_starGift {
        public static final int constructor = 1237678029;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1237678029);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
        }
    }

    public static class TL_starGift_layer202 extends TL_starGift {
        public static final int constructor = 46953416;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.can_upgrade = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(46953416);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.can_upgrade);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
        }
    }

    public static class TL_starGift_layer206 extends TL_starGift {
        public static final int constructor = -970274264;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.can_upgrade = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.availability_resale = inputSerializedData.readInt64(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_min_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.title = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-970274264);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.can_upgrade);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.availability_resale);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.resell_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.title);
            }
        }
    }

    public static class TL_starGift_layer209 extends TL_starGift {
        public static final int constructor = 2139438098;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.can_upgrade = TLObject.hasFlag(this.flags, 8);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.availability_resale = inputSerializedData.readInt64(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_min_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2139438098);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.can_upgrade);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.availability_resale);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.resell_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starGift_layer212 extends TL_starGift {
        public static final int constructor = 12386139;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.can_upgrade = TLObject.hasFlag(this.flags, 8);
            this.require_premium = TLObject.hasFlag(this.flags, 128);
            this.limited_per_user = TLObject.hasFlag(this.flags, 256);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.availability_resale = inputSerializedData.readInt64(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_min_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.per_user_total = inputSerializedData.readInt32(z);
                this.per_user_remains = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(12386139);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.can_upgrade);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 128, this.require_premium);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 256, this.limited_per_user);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.availability_resale);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.resell_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.per_user_total);
                outputSerializedData.writeInt32(this.per_user_remains);
            }
        }
    }

    public static class TL_starGift_layer217 extends TL_starGift {
        public static final int constructor = -2136190013;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.can_upgrade = TLObject.hasFlag(this.flags, 8);
            this.require_premium = TLObject.hasFlag(this.flags, 128);
            this.limited_per_user = TLObject.hasFlag(this.flags, 256);
            this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.availability_resale = inputSerializedData.readInt64(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_min_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.per_user_total = inputSerializedData.readInt32(z);
                this.per_user_remains = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.locked_until_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-2136190013);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.can_upgrade);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 128, this.require_premium);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 256, this.limited_per_user);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 1024, this.peer_color_available);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.availability_resale);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.resell_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.per_user_total);
                outputSerializedData.writeInt32(this.per_user_remains);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.locked_until_date);
            }
        }
    }

    public static class TL_starGift_layer219 extends TL_starGift {
        public static final int constructor = 463097215;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.limited = TLObject.hasFlag(readInt32, 1);
            this.sold_out = TLObject.hasFlag(this.flags, 2);
            this.birthday = TLObject.hasFlag(this.flags, 4);
            this.can_upgrade = TLObject.hasFlag(this.flags, 8);
            this.require_premium = TLObject.hasFlag(this.flags, 128);
            this.limited_per_user = TLObject.hasFlag(this.flags, 256);
            this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
            this.auction = TLObject.hasFlag(this.flags, 2048);
            this.id = inputSerializedData.readInt64(z);
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.availability_remains = inputSerializedData.readInt32(z);
                this.availability_total = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.availability_resale = inputSerializedData.readInt64(z);
            }
            this.convert_stars = inputSerializedData.readInt64(z);
            if (TLObject.hasFlag(this.flags, 2)) {
                this.first_sale_date = inputSerializedData.readInt32(z);
                this.last_sale_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.upgrade_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                this.resell_min_stars = inputSerializedData.readInt64(z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.per_user_total = inputSerializedData.readInt32(z);
                this.per_user_remains = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.locked_until_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                this.auction_slug = inputSerializedData.readString(z);
                this.gifts_per_round = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(463097215);
            int flag = TLObject.setFlag(this.flags, 1, this.limited);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.sold_out);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.birthday);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 8, this.can_upgrade);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 128, this.require_premium);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 256, this.limited_per_user);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 1024, this.peer_color_available);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 2048, this.auction);
            this.flags = flag8;
            outputSerializedData.writeInt32(flag8);
            outputSerializedData.writeInt64(this.id);
            this.sticker.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt64(this.stars);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.availability_remains);
                outputSerializedData.writeInt32(this.availability_total);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.availability_resale);
            }
            outputSerializedData.writeInt64(this.convert_stars);
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.first_sale_date);
                outputSerializedData.writeInt32(this.last_sale_date);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt64(this.upgrade_stars);
            }
            if (TLObject.hasFlag(this.flags, 16)) {
                outputSerializedData.writeInt64(this.resell_min_stars);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 64)) {
                this.released_by.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.per_user_total);
                outputSerializedData.writeInt32(this.per_user_remains);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                outputSerializedData.writeInt32(this.locked_until_date);
            }
            if (TLObject.hasFlag(this.flags, 2048)) {
                outputSerializedData.writeString(this.auction_slug);
                outputSerializedData.writeInt32(this.gifts_per_round);
            }
        }
    }

    public static class TL_starsAmount extends StarsAmount {
        public static final int constructor = -1145654109;

        @Override
        public vk getCurrency() {
            return vk.a;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.amount = inputSerializedData.readInt64(z);
            this.nanos = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1145654109);
            outputSerializedData.writeInt64(this.amount);
            outputSerializedData.writeInt32(this.nanos);
        }
    }

    public static class TL_starsSubscription_old extends ktc {
        public static final int constructor = -797707802;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.canceled = TLObject.hasFlag(readInt32, 1);
            this.can_refulfill = TLObject.hasFlag(this.flags, 2);
            this.missing_balance = TLObject.hasFlag(this.flags, 4);
            this.id = inputSerializedData.readString(z);
            this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.until_date = inputSerializedData.readInt32(z);
            this.pricing = jtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-797707802);
            int flag = TLObject.setFlag(this.flags, 1, this.canceled);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.can_refulfill);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.missing_balance);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.id);
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.until_date);
            this.pricing.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_starsTonAmount extends StarsAmount {
        public static final int constructor = 1957618656;

        @Override
        public vk getCurrency() {
            return vk.b;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.amount = inputSerializedData.readInt64(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1957618656);
            outputSerializedData.writeInt64(this.amount);
        }
    }

    public static class TL_starsTransaction extends StarsTransaction {
        public static final int constructor = 1093423351;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.floodskip = TLObject.hasFlag(this.flags, 32768);
            this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
            this.paid_message = TLObject.hasFlag(this.flags, 524288);
            this.premium_gift = TLObject.hasFlag(this.flags, 1048576);
            this.business_transfer = TLObject.hasFlag(this.flags, 2097152);
            this.stargift_resale = TLObject.hasFlag(this.flags, 4194304);
            this.posts_search = TLObject.hasFlag(this.flags, 16777216);
            this.stargift_prepaid_upgrade = TLObject.hasFlag(this.flags, 33554432);
            this.stargift_drop_original_details = TLObject.hasFlag(this.flags, 67108864);
            this.phonegroup_message = TLObject.hasFlag(this.flags, 134217728);
            this.stargift_auction_bid = TLObject.hasFlag(this.flags, 268435456);
            this.offer = TLObject.hasFlag(this.flags, 536870912);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = Vector.deserialize(inputSerializedData, new nfe((byte) 17), z);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.floodskip_number = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.starref_commission_permille = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.starref_amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.paid_messages = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.premium_gift_months = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8388608)) {
                this.ads_proceeds_from_date = inputSerializedData.readInt32(z);
                this.ads_proceeds_to_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                this.story_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1093423351);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 32768, this.floodskip);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 262144, this.stargift_upgrade);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 524288, this.paid_message);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1048576, this.premium_gift);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 2097152, this.business_transfer);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 4194304, this.stargift_resale);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 16777216, this.posts_search);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, 33554432, this.stargift_prepaid_upgrade);
            this.flags = flag14;
            int flag15 = TLObject.setFlag(flag14, 67108864, this.stargift_drop_original_details);
            this.flags = flag15;
            int flag16 = TLObject.setFlag(flag15, 134217728, this.phonegroup_message);
            this.flags = flag16;
            int flag17 = TLObject.setFlag(flag16, 268435456, this.stargift_auction_bid);
            this.flags = flag17;
            int flag18 = TLObject.setFlag(flag17, 536870912, this.offer);
            this.flags = flag18;
            outputSerializedData.writeInt32(flag18);
            outputSerializedData.writeString(this.id);
            this.amount.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, this.extended_media);
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.floodskip_number);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.starref_commission_permille);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer.serializeToStream(outputSerializedData);
                this.starref_amount.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                outputSerializedData.writeInt32(this.paid_messages);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                outputSerializedData.writeInt32(this.premium_gift_months);
            }
            if (TLObject.hasFlag(this.flags, 8388608)) {
                outputSerializedData.writeInt32(this.ads_proceeds_from_date);
                outputSerializedData.writeInt32(this.ads_proceeds_to_date);
            }
            if (TLObject.hasFlag(this.flags, 1073741824)) {
                outputSerializedData.writeInt32(this.story_id);
            }
        }
    }

    public static class TL_starsTransaction_layer181 extends StarsTransaction {
        public static final int constructor = -865044046;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-865044046);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount.amount);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starsTransaction_layer182 extends TL_starsTransaction {
        public static final int constructor = -1442789224;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1442789224);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount.amount);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
        }
    }

    public static class TL_starsTransaction_layer185 extends TL_starsTransaction {
        public static final int constructor = 766853519;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(766853519);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            outputSerializedData.writeInt32(flag4);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount.amount);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
        }
    }

    public static class TL_starsTransaction_layer186 extends TL_starsTransaction {
        public static final int constructor = 1127934763;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1127934763);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount.amount);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
        }
    }

    public static class TL_starsTransaction_layer188 extends TL_starsTransaction {
        public static final int constructor = -294313259;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-294313259);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount.amount);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
        }
    }

    public static class TL_starsTransaction_layer191 extends TL_starsTransaction {
        public static final int constructor = 178185410;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(178185410);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            outputSerializedData.writeInt32(flag6);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount.amount);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starsTransaction_layer194 extends TL_starsTransaction {
        public static final int constructor = 903148150;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.floodskip = TLObject.hasFlag(this.flags, 32768);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.ofStars(inputSerializedData.readInt64(z));
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.floodskip_number = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(903148150);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 32768, this.floodskip);
            this.flags = flag7;
            outputSerializedData.writeInt32(flag7);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeInt64(this.amount.amount);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.floodskip_number);
            }
        }
    }

    public static class TL_starsTransaction_layer199 extends TL_starsTransaction {
        public static final int constructor = 1692387622;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.floodskip = TLObject.hasFlag(this.flags, 32768);
            this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
            this.paid_message = TLObject.hasFlag(this.flags, 524288);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.floodskip_number = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.starref_commission_permille = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.starref_amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1692387622);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 32768, this.floodskip);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 262144, this.stargift_upgrade);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 524288, this.paid_message);
            this.flags = flag9;
            outputSerializedData.writeInt32(flag9);
            outputSerializedData.writeString(this.id);
            this.amount.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.floodskip_number);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.starref_commission_permille);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer.serializeToStream(outputSerializedData);
                this.starref_amount.serializeToStream(outputSerializedData);
            }
        }
    }

    public static class TL_starsTransaction_layer199_2 extends TL_starsTransaction {
        public static final int constructor = -321582812;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.floodskip = TLObject.hasFlag(this.flags, 32768);
            this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
            this.paid_message = TLObject.hasFlag(this.flags, 524288);
            this.premium_gift = TLObject.hasFlag(this.flags, 1048576);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.floodskip_number = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.starref_commission_permille = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.starref_amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.paid_messages = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-321582812);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 32768, this.floodskip);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 262144, this.stargift_upgrade);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 524288, this.paid_message);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1048576, this.premium_gift);
            this.flags = flag10;
            outputSerializedData.writeInt32(flag10);
            outputSerializedData.writeString(this.id);
            this.amount.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.floodskip_number);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.starref_commission_permille);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer.serializeToStream(outputSerializedData);
                this.starref_amount.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                outputSerializedData.writeInt32(this.paid_messages);
            }
        }
    }

    public static class TL_starsTransaction_layer205 extends TL_starsTransaction {
        public static final int constructor = -1549805238;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.floodskip = TLObject.hasFlag(this.flags, 32768);
            this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
            this.paid_message = TLObject.hasFlag(this.flags, 524288);
            this.premium_gift = TLObject.hasFlag(this.flags, 1048576);
            this.stargift_resale = TLObject.hasFlag(this.flags, 4194304);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.floodskip_number = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.starref_commission_permille = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.starref_amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.paid_messages = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.premium_gift_months = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1549805238);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 32768, this.floodskip);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 262144, this.stargift_upgrade);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 524288, this.paid_message);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1048576, this.premium_gift);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 4194304, this.stargift_resale);
            this.flags = flag11;
            outputSerializedData.writeInt32(flag11);
            outputSerializedData.writeString(this.id);
            this.amount.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.floodskip_number);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.starref_commission_permille);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer.serializeToStream(outputSerializedData);
                this.starref_amount.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                outputSerializedData.writeInt32(this.paid_messages);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                outputSerializedData.writeInt32(this.premium_gift_months);
            }
        }
    }

    public static class TL_starsTransaction_layer239 extends TL_starsTransaction {
        public static final int constructor = 325426864;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.refund = TLObject.hasFlag(readInt32, 8);
            this.pending = TLObject.hasFlag(this.flags, 16);
            this.failed = TLObject.hasFlag(this.flags, 64);
            this.gift = TLObject.hasFlag(this.flags, 1024);
            this.reaction = TLObject.hasFlag(this.flags, 2048);
            this.subscription = TLObject.hasFlag(this.flags, 4096);
            this.floodskip = TLObject.hasFlag(this.flags, 32768);
            this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
            this.paid_message = TLObject.hasFlag(this.flags, 524288);
            this.premium_gift = TLObject.hasFlag(this.flags, 1048576);
            this.business_transfer = TLObject.hasFlag(this.flags, 2097152);
            this.stargift_resale = TLObject.hasFlag(this.flags, 4194304);
            this.posts_search = TLObject.hasFlag(this.flags, 16777216);
            this.stargift_prepaid_upgrade = TLObject.hasFlag(this.flags, 33554432);
            this.stargift_drop_original_details = TLObject.hasFlag(this.flags, 67108864);
            this.phonegroup_message = TLObject.hasFlag(this.flags, 134217728);
            this.stargift_auction_bid = TLObject.hasFlag(this.flags, 268435456);
            this.offer = TLObject.hasFlag(this.flags, 536870912);
            this.id = inputSerializedData.readString(z);
            this.amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
            this.peer = ntc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.title = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.description = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo = z4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                this.transaction_date = inputSerializedData.readInt32(z);
                this.transaction_url = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                this.bot_payload = inputSerializedData.readByteArray(z);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                this.msg_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                this.extended_media = imd.b(Vector.deserialize(inputSerializedData, new rfe((byte) 14), z));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                this.subscription_period = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                this.giveaway_post_id = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift = StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                this.floodskip_number = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                this.starref_commission_permille = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.starref_amount = StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                this.paid_messages = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                this.premium_gift_months = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 8388608)) {
                this.ads_proceeds_from_date = inputSerializedData.readInt32(z);
                this.ads_proceeds_to_date = inputSerializedData.readInt32(z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(325426864);
            int flag = TLObject.setFlag(this.flags, 8, this.refund);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 16, this.pending);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 64, this.failed);
            this.flags = flag3;
            int flag4 = TLObject.setFlag(flag3, 1024, this.gift);
            this.flags = flag4;
            int flag5 = TLObject.setFlag(flag4, 2048, this.reaction);
            this.flags = flag5;
            int flag6 = TLObject.setFlag(flag5, 4096, this.subscription);
            this.flags = flag6;
            int flag7 = TLObject.setFlag(flag6, 32768, this.floodskip);
            this.flags = flag7;
            int flag8 = TLObject.setFlag(flag7, 262144, this.stargift_upgrade);
            this.flags = flag8;
            int flag9 = TLObject.setFlag(flag8, 524288, this.paid_message);
            this.flags = flag9;
            int flag10 = TLObject.setFlag(flag9, 1048576, this.premium_gift);
            this.flags = flag10;
            int flag11 = TLObject.setFlag(flag10, 2097152, this.business_transfer);
            this.flags = flag11;
            int flag12 = TLObject.setFlag(flag11, 4194304, this.stargift_resale);
            this.flags = flag12;
            int flag13 = TLObject.setFlag(flag12, 16777216, this.posts_search);
            this.flags = flag13;
            int flag14 = TLObject.setFlag(flag13, 33554432, this.stargift_prepaid_upgrade);
            this.flags = flag14;
            int flag15 = TLObject.setFlag(flag14, 67108864, this.stargift_drop_original_details);
            this.flags = flag15;
            int flag16 = TLObject.setFlag(flag15, 134217728, this.phonegroup_message);
            this.flags = flag16;
            int flag17 = TLObject.setFlag(flag16, 268435456, this.stargift_auction_bid);
            this.flags = flag17;
            int flag18 = TLObject.setFlag(flag17, 536870912, this.offer);
            this.flags = flag18;
            outputSerializedData.writeInt32(flag18);
            outputSerializedData.writeString(this.id);
            this.amount.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.title);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeString(this.description);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.photo.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32)) {
                outputSerializedData.writeInt32(this.transaction_date);
                outputSerializedData.writeString(this.transaction_url);
            }
            if (TLObject.hasFlag(this.flags, 128)) {
                outputSerializedData.writeByteArray(this.bot_payload);
            }
            if (TLObject.hasFlag(this.flags, 256)) {
                outputSerializedData.writeInt32(this.msg_id);
            }
            if (TLObject.hasFlag(this.flags, 512)) {
                Vector.serialize(outputSerializedData, imd.a(this.extended_media));
            }
            if (TLObject.hasFlag(this.flags, 4096)) {
                outputSerializedData.writeInt32(this.subscription_period);
            }
            if (TLObject.hasFlag(this.flags, 8192)) {
                outputSerializedData.writeInt32(this.giveaway_post_id);
            }
            if (TLObject.hasFlag(this.flags, 16384)) {
                this.stargift.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 32768)) {
                outputSerializedData.writeInt32(this.floodskip_number);
            }
            if (TLObject.hasFlag(this.flags, 65536)) {
                outputSerializedData.writeInt32(this.starref_commission_permille);
            }
            if (TLObject.hasFlag(this.flags, 131072)) {
                this.starref_peer.serializeToStream(outputSerializedData);
                this.starref_amount.serializeToStream(outputSerializedData);
            }
            if (TLObject.hasFlag(this.flags, 524288)) {
                outputSerializedData.writeInt32(this.paid_messages);
            }
            if (TLObject.hasFlag(this.flags, 1048576)) {
                outputSerializedData.writeInt32(this.premium_gift_months);
            }
            if (TLObject.hasFlag(this.flags, 8388608)) {
                outputSerializedData.writeInt32(this.ads_proceeds_from_date);
                outputSerializedData.writeInt32(this.ads_proceeds_to_date);
            }
        }
    }

    public static class paidReactionPrivacyAnonymous extends PaidReactionPrivacy {
        public static final int constructor = 520887001;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(520887001);
        }
    }

    public static class paidReactionPrivacyDefault extends PaidReactionPrivacy {
        public static final int constructor = 543872158;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(543872158);
        }
    }

    public static class paidReactionPrivacyPeer extends PaidReactionPrivacy {
        public static final int constructor = -596837136;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-596837136);
            this.peer.serializeToStream(outputSerializedData);
        }
    }

    public static class resaleStarGifts extends TLObject {
        public static final int constructor = 1330206437;
        public static final int constructor_layer238 = -1803939105;
        public long attributes_hash;
        public int count;
        public int flags;
        public String next_offset;
        public int unlisted_count;
        public ArrayList<StarGift> gifts = new ArrayList<>();
        public ArrayList<xrc> attributes = new ArrayList<>();
        public ArrayList<bxb> chats = new ArrayList<>();
        public ArrayList<yrc> counters = new ArrayList<>();
        public ArrayList<k2d> users = new ArrayList<>();

        public static resaleStarGifts TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            resaleStarGifts resalestargifts;
            if (1330206437 != i && -1803939105 != i) {
                resalestargifts = null;
            } else {
                resalestargifts = new resaleStarGifts();
            }
            return (resaleStarGifts) TLObject.TLdeserialize(resaleStarGifts.class, resalestargifts, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.count = inputSerializedData.readInt32(z);
            this.gifts = Vector.deserialize(inputSerializedData, new rfe((byte) 15), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.next_offset = inputSerializedData.readString(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
                this.attributes_hash = inputSerializedData.readInt64(z);
            }
            this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.counters = Vector.deserialize(inputSerializedData, new rfe((byte) 16), z);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                this.unlisted_count = inputSerializedData.readInt32(z);
            }
            this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1330206437);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt32(this.count);
            Vector.serialize(outputSerializedData, this.gifts);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeString(this.next_offset);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                Vector.serialize(outputSerializedData, this.attributes);
                outputSerializedData.writeInt64(this.attributes_hash);
            }
            Vector.serialize(outputSerializedData, this.chats);
            if (TLObject.hasFlag(this.flags, 4)) {
                Vector.serialize(outputSerializedData, this.counters);
            }
            if (TLObject.hasFlag(this.flags, 8)) {
                outputSerializedData.writeInt32(this.unlisted_count);
            }
            Vector.serialize(outputSerializedData, this.users);
        }
    }

    public static class starGiftAttributeBackdrop_layer202 extends jsc {
        public static final int constructor = -1809377438;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.name = inputSerializedData.readString(z);
            this.center_color = inputSerializedData.readInt32(z);
            this.edge_color = inputSerializedData.readInt32(z);
            this.pattern_color = inputSerializedData.readInt32(z);
            this.text_color = inputSerializedData.readInt32(z);
            int readInt32 = inputSerializedData.readInt32(z);
            ?? tLObject = new TLObject();
            tLObject.permille = readInt32;
            this.rarity = tLObject;
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1809377438);
            outputSerializedData.writeString(this.name);
            outputSerializedData.writeInt32(this.center_color);
            outputSerializedData.writeInt32(this.edge_color);
            outputSerializedData.writeInt32(this.pattern_color);
            outputSerializedData.writeInt32(this.text_color);
            outputSerializedData.writeInt32(h3i.a(this));
        }
    }

    public static class starGiftUpgradeAttributes extends TLObject {
        public static final int constructor = 1187439471;
        public ArrayList<xrc> attributes = new ArrayList<>();

        public static starGiftUpgradeAttributes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            starGiftUpgradeAttributes stargiftupgradeattributes;
            if (1187439471 != i) {
                stargiftupgradeattributes = null;
            } else {
                stargiftupgradeattributes = new starGiftUpgradeAttributes();
            }
            return (starGiftUpgradeAttributes) TLObject.TLdeserialize(starGiftUpgradeAttributes.class, stargiftupgradeattributes, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.attributes = Vector.deserialize(inputSerializedData, (Vector.TLDeserializer) new rfe((byte) 12), false);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1187439471);
            Vector.serialize(outputSerializedData, this.attributes);
        }
    }
}
