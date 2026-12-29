package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class zhd extends TLObject {
    public static zhd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -666824391) {
            if (i != 1314881805) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (zhd) TLObject.TLdeserialize("payments.PaymentResult", tLObject, inputSerializedData, i, z);
    }
}
