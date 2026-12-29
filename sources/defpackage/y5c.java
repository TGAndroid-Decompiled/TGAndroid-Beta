package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class y5c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static y5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        z5c z5cVar;
        if (i != 448771445) {
            if (i != 1928391342) {
                z5cVar = null;
            } else {
                z5cVar = new z5c((byte) 1);
            }
        } else {
            z5cVar = new z5c((byte) 0);
        }
        return (y5c) TLObject.TLdeserialize("InputDocument", z5cVar, inputSerializedData, i, z);
    }
}
