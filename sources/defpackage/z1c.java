package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class z1c extends TLObject {
    public static z1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 1209970170) {
            if (i != 2048790993) {
                tLObject = null;
            } else {
                tLObject = new a2c();
            }
        } else {
            tLObject = new TLObject();
        }
        return (z1c) TLObject.TLdeserialize("EmojiList", tLObject, inputSerializedData, i, z);
    }
}
