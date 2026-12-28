package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class x7c extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;

    public static x7c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2044933984:
                tLObject = new TLObject();
                break;
            case -1645763991:
                tLObject = new TLObject();
                break;
            case -930399486:
                tLObject = new TLObject();
                break;
            case -427863538:
                tLObject = new TLObject();
                break;
            case -4838507:
                tLObject = new TLObject();
                break;
            case 42402760:
                tLObject = new TLObject();
                break;
            case 80008398:
                tLObject = new TLObject();
                break;
            case 485912992:
                tLObject = new TLObject();
                break;
            case 701560302:
                tLObject = new TLObject();
                break;
            case 1153562857:
                tLObject = new TLObject();
                break;
            case 1232373075:
                tLObject = new TLObject();
                break;
            case 2044861011:
                tLObject = new TLRPC.TL_inputStickerSetDice_layer111();
                break;
            default:
                tLObject = null;
                break;
        }
        return (x7c) TLObject.TLdeserialize("InputStickerSet", tLObject, inputSerializedData, i, z);
    }
}
