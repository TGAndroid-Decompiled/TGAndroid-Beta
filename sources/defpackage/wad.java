package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class wad extends TLObject {
    public static wad a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -323604576) {
            if (i != 2043617685) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.categories = new ArrayList<>();
            tLObject2.selected = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (wad) TLObject.TLdeserialize("feed.InterestCategories", tLObject, inputSerializedData, i, z);
    }
}
