package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class whc extends TLObject {
    public String attachPath;
    public float downloadProgress;
    public float uploadProgress;

    public static whc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1386050360) {
            if (i != -297296796) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (whc) TLObject.TLdeserialize("MessageExtendedMedia", tLObject, inputSerializedData, i, z);
    }
}
