package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class yhc extends TLObject {
    public String id;
    public String provider_charge_id;

    public static yhc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-368917890 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (yhc) TLObject.TLdeserialize("paymentCharge", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "paymentCharge";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.provider_charge_id = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-368917890);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.provider_charge_id);
    }
}
