package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class z7d extends TLObject {
    public ArrayList<k2d> users = new ArrayList<>();

    public static z7d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject z7dVar;
        if (i != -1040948989) {
            if (i != 1822232318) {
                z7dVar = null;
            } else {
                z7dVar = new a8d();
            }
        } else {
            z7dVar = new z7d();
        }
        return (z7d) TLObject.TLdeserialize("aicompose.Tones", z7dVar, inputSerializedData, i, z);
    }
}
