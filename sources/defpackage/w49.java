package defpackage;

import java.util.LinkedHashMap;
public abstract class w49 {
    public static final LinkedHashMap a;

    static {
        e48[] e48VarArr = {new e48(w64.UNKNOWN_ERR, new i1((byte) 26)), new e48(w64.ABORT_ERR, new i1((byte) 0)), new e48(w64.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new e48(w64.CONSTRAINT_ERR, new i1((byte) 1)), new e48(w64.DATA_ERR, new i1((byte) 3)), new e48(w64.INVALID_STATE_ERR, new i1((byte) 10)), new e48(w64.ENCODING_ERR, new i1((byte) 4)), new e48(w64.NETWORK_ERR, new i1((byte) 12)), new e48(w64.NOT_ALLOWED_ERR, new i1((byte) 14)), new e48(w64.NOT_SUPPORTED_ERR, new i1((byte) 17)), new e48(w64.SECURITY_ERR, new i1((byte) 22)), new e48(w64.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(lp6.b(12));
        lp6.d(linkedHashMap, e48VarArr);
        a = linkedHashMap;
    }
}
