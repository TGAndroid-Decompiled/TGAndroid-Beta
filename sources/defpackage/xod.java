package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class xod extends TLObject {
    public int date;
    public ywb file;

    public static xod a(InputSerializedData inputSerializedData, int i, boolean z) {
        yod yodVar;
        if (i != -1802240206) {
            if (i != 1443858741) {
                yodVar = null;
            } else {
                yodVar = new yod((byte) 1);
            }
        } else {
            yodVar = new yod((byte) 0);
        }
        return (xod) TLObject.TLdeserialize("messages.SentEncryptedMessage", yodVar, inputSerializedData, i, z);
    }
}
