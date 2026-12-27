package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class z8c extends TLObject {
    public static z8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -822614104:
                tLObject = new TLObject();
                break;
            case -607231095:
                tLObject = new TLObject();
                break;
            case -259174037:
                tLObject = new TLObject();
                break;
            case 910391095:
                tLObject = new TLObject();
                break;
            case 2029777832:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (z8c) TLObject.TLdeserialize("StarGiftAttributeRarity", tLObject, inputSerializedData, i, z);
    }
}
