package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wxc extends TLObject {
    public long bot_id;
    public int commission_permille;
    public xxc daily_revenue_per_user = zbi.b(0);
    public int duration_months;
    public int end_date;
    public int flags;

    public static wxc a(InputSerializedData inputSerializedData, int i, boolean z) {
        wxc wxcVar;
        if (-586389774 != i) {
            wxcVar = null;
        } else {
            wxcVar = new wxc();
        }
        return (wxc) TLObject.TLdeserialize("starRefProgram", wxcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "starRefProgram";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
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
            this.daily_revenue_per_user = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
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
