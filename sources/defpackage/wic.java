package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class wic extends TLObject {
    public long access_hash;
    public long admin_id;
    public boolean conference_supported;
    public ArrayList<ljc> connections = new ArrayList<>();
    public vxb custom_parameters;
    public int date;
    public byte[] g_a_hash;
    public byte[] g_a_or_b;
    public byte[] g_b;
    public long id;
    public long key_fingerprint;
    public boolean need_debug;
    public boolean need_rating;
    public boolean p2p_allowed;
    public long participant_id;
    public cjc protocol;
    public xic reason;
    public int receive_date;
    public boolean video;

    public static wic a(InputSerializedData inputSerializedData, int i, boolean z) {
        wic wicVar;
        switch (i) {
            case -1770029977:
                wicVar = new wic();
                break;
            case -987599081:
                wicVar = new wic();
                break;
            case 347139340:
                wicVar = new wic();
                break;
            case 810769141:
                wicVar = new wic();
                break;
            case 912311057:
                wicVar = new wic();
                break;
            case 1355435489:
                wicVar = new wic();
                break;
            case 1399245077:
                wicVar = new wic();
                break;
            default:
                wicVar = null;
                break;
        }
        return (wic) TLObject.TLdeserialize("PhoneCall", wicVar, inputSerializedData, i, z);
    }
}
