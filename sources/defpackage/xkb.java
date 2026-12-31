package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class xkb extends TLObject {
    public static final int a = 0;
    public long amount;
    public int date;
    public int pos;

    @Override
    public final String getName() {
        return "auctionBidLevel";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pos = inputSerializedData.readInt32(z);
        this.amount = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(822231244);
        outputSerializedData.writeInt32(this.pos);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.date);
    }
}
