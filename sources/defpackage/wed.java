package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wed extends ved {
    public long admin_disallowed_chat_id;
    public String disallowed_country;
    private int flags;
    public int joined_too_early_date;
    public boolean participating;
    public boolean preparing_results;
    public int start_date;

    @Override
    public final String getName() {
        return "payments.giveawayInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.participating = TLObject.hasFlag(readInt32, 1);
        this.preparing_results = TLObject.hasFlag(this.flags, 8);
        this.start_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.joined_too_early_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.admin_disallowed_chat_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.disallowed_country = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1130879648);
        int flag = TLObject.setFlag(this.flags, 1, this.participating);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.preparing_results);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.start_date);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.joined_too_early_date);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.admin_disallowed_chat_id);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.disallowed_country);
        }
    }
}
