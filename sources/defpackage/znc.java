package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class znc extends TLObject {
    public long access_hash;
    public long admin_id;
    public boolean conference_supported;
    public ArrayList<poc> connections = new ArrayList<>();
    public nub custom_parameters;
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
    public foc protocol;
    public aoc reason;
    public int receive_date;
    public boolean video;

    public static znc a(InputSerializedData inputSerializedData, int i, boolean z) {
        znc zncVar;
        switch (i) {
            case -1770029977:
                zncVar = new znc();
                break;
            case -987599081:
                zncVar = new znc();
                break;
            case 347139340:
                zncVar = new znc();
                break;
            case 810769141:
                zncVar = new znc();
                break;
            case 912311057:
                zncVar = new znc();
                break;
            case 1355435489:
                zncVar = new znc();
                break;
            case 1399245077:
                zncVar = new znc();
                break;
            default:
                zncVar = null;
                break;
        }
        return (znc) TLObject.TLdeserialize("PhoneCall", zncVar, inputSerializedData, i, z);
    }
}
