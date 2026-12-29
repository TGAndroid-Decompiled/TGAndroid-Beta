package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class xgc extends aec {
    public boolean expired;
    public TL_stars.StarGift gift;
    public TL_stars.StarsAmount price;

    @Override
    public final String getName() {
        return "messageActionStarGiftPurchaseOfferDeclined";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.expired = TLObject.hasFlag(readInt32, 1);
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.price = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1940760427);
        int flag = TLObject.setFlag(this.flags, 1, this.expired);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.gift.serializeToStream(outputSerializedData);
        this.price.serializeToStream(outputSerializedData);
    }
}
