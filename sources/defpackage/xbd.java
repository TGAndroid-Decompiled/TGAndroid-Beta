package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class xbd extends TLObject {
    public static xbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != 639736408) {
            if (i != 1987928555) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.palette_colors = new ArrayList<>();
                tLObject2.bg_colors = new ArrayList<>();
                tLObject2.story_colors = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            ?? tLObject3 = new TLObject();
            tLObject3.colors = new ArrayList<>();
            tLObject = tLObject3;
        }
        return (xbd) TLObject.TLdeserialize("help.PeerColorSet", tLObject, inputSerializedData, i, z);
    }
}
