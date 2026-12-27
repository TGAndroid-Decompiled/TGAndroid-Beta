package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class y8c extends TLObject {
    public static final int a = 0;
    public TL_stars.StarGift gift;
    public TL_stars.StarGiftAuctionState state;
    public TL_stars.TL_StarGiftAuctionUserState user_state;

    @Override
    public final String getName() {
        return "starGiftActiveAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = TL_stars.StarGiftAuctionState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = TL_stars.TL_StarGiftAuctionUserState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-753154979);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
    }
}
