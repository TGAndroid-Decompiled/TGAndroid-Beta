package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wsc extends usc {
    public long average_price;
    public int end_date;
    private int flags;
    public int fragment_listed_count;
    public String fragment_listed_url;
    public int listed_count;
    public int start_date;

    @Override
    public final String getName() {
        return "starGiftAuctionStateFinished";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.start_date = inputSerializedData.readInt32(z);
        this.end_date = inputSerializedData.readInt32(z);
        this.average_price = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.listed_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.fragment_listed_count = inputSerializedData.readInt32(z);
            this.fragment_listed_url = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1758614593);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.start_date);
        outputSerializedData.writeInt32(this.end_date);
        outputSerializedData.writeInt64(this.average_price);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.listed_count);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.fragment_listed_count);
            outputSerializedData.writeString(this.fragment_listed_url);
        }
    }
}
