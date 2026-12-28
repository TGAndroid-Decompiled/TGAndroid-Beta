package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class xbd extends TLObject {
    public static xbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1103615738) {
            if (i != -958657434) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.sets = new ArrayList<>();
            tLObject2.unread = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (xbd) TLObject.TLdeserialize("messages.FeaturedStickers", tLObject, inputSerializedData, i, z);
    }
}
