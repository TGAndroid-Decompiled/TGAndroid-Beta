package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class w7c extends TLObject {
    public long access_hash;
    public long user_id;

    public static w7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1182234929:
                tLObject = new TLObject();
                break;
            case -668391402:
                tLObject = new TLObject();
                break;
            case -233744186:
                tLObject = new TLObject();
                break;
            case -138301121:
                tLObject = new TLObject();
                break;
            case 497305826:
                tLObject = new TLObject();
                break;
            case 756118935:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        return (w7c) TLObject.TLdeserialize("InputUser", tLObject, inputSerializedData, i, z);
    }
}
