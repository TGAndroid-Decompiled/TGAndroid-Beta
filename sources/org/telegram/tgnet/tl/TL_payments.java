package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TL_payments {

    public static class TL_StarGiftAuctionState extends TLObject {
        public static final int constructor = 1798960364;
        public ArrayList<TLRPC.Chat> chats;
        public TL_stars.StarGift gift;
        public TL_stars.StarGiftAuctionState state;
        public int timeout;
        public TL_stars.TL_StarGiftAuctionUserState user_state;
        public ArrayList<TLRPC.User> users;

        public static TL_StarGiftAuctionState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_StarGiftAuctionState tL_StarGiftAuctionState;
            if (1798960364 != i) {
                tL_StarGiftAuctionState = null;
            } else {
                tL_StarGiftAuctionState = new TL_StarGiftAuctionState();
            }
            return (TL_StarGiftAuctionState) TLObject.TLdeserialize(TL_StarGiftAuctionState.class, tL_StarGiftAuctionState, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.state = TL_stars.StarGiftAuctionState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.user_state = TL_stars.TL_StarGiftAuctionUserState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.timeout = inputSerializedData.readInt32(z);
            this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
            this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1798960364);
            this.gift.serializeToStream(outputSerializedData);
            this.state.serializeToStream(outputSerializedData);
            this.user_state.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.timeout);
            Vector.serialize(outputSerializedData, this.users);
            Vector.serialize(outputSerializedData, this.chats);
        }
    }

    public static class starRefProgram extends TLObject {
        public static final int constructor = -586389774;
        public long bot_id;
        public int commission_permille;
        public TL_stars.StarsAmount daily_revenue_per_user = TL_stars.StarsAmount.ofStars(0);
        public int duration_months;
        public int end_date;
        public int flags;

        public static starRefProgram TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            starRefProgram starrefprogram;
            if (-586389774 != i) {
                starrefprogram = null;
            } else {
                starrefprogram = new starRefProgram();
            }
            return (starRefProgram) TLObject.TLdeserialize(starRefProgram.class, starrefprogram, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.bot_id = inputSerializedData.readInt64(z);
            this.commission_permille = inputSerializedData.readInt32(z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.duration_months = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                this.end_date = inputSerializedData.readInt32(z);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.daily_revenue_per_user = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-586389774);
            outputSerializedData.writeInt32(this.flags);
            outputSerializedData.writeInt64(this.bot_id);
            outputSerializedData.writeInt32(this.commission_permille);
            if (TLObject.hasFlag(this.flags, 1)) {
                outputSerializedData.writeInt32(this.duration_months);
            }
            if (TLObject.hasFlag(this.flags, 2)) {
                outputSerializedData.writeInt32(this.end_date);
            }
            if (TLObject.hasFlag(this.flags, 4)) {
                this.daily_revenue_per_user.serializeToStream(outputSerializedData);
            }
        }
    }
}
