package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class w4c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static w4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        x4c x4cVar;
        if (i != 483901197) {
            if (i != 1001634122) {
                x4cVar = null;
            } else {
                x4cVar = new x4c((byte) 0);
            }
        } else {
            x4cVar = new x4c((byte) 1);
        }
        return (w4c) TLObject.TLdeserialize("InputPhoto", x4cVar, inputSerializedData, i, z);
    }
}
