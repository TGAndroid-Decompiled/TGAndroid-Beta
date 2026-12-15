package defpackage;

import java.util.LinkedHashMap;
public abstract class z69 {
    public static final LinkedHashMap a;

    static {
        f68[] f68VarArr = {new f68(p74.UNKNOWN_ERR, new i1((byte) 26)), new f68(p74.ABORT_ERR, new i1((byte) 0)), new f68(p74.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new f68(p74.CONSTRAINT_ERR, new i1((byte) 1)), new f68(p74.DATA_ERR, new i1((byte) 3)), new f68(p74.INVALID_STATE_ERR, new i1((byte) 10)), new f68(p74.ENCODING_ERR, new i1((byte) 4)), new f68(p74.NETWORK_ERR, new i1((byte) 12)), new f68(p74.NOT_ALLOWED_ERR, new i1((byte) 14)), new f68(p74.NOT_SUPPORTED_ERR, new i1((byte) 17)), new f68(p74.SECURITY_ERR, new i1((byte) 22)), new f68(p74.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(nr6.b(12));
        nr6.d(linkedHashMap, f68VarArr);
        a = linkedHashMap;
    }
}
