package defpackage;

import java.util.LinkedHashMap;
public abstract class w89 {
    public static final LinkedHashMap a;

    static {
        z78[] z78VarArr = {new z78(n74.UNKNOWN_ERR, new i1((byte) 26)), new z78(n74.ABORT_ERR, new i1((byte) 0)), new z78(n74.ATTESTATION_NOT_PRIVATE_ERR, new i1((byte) 16)), new z78(n74.CONSTRAINT_ERR, new i1((byte) 1)), new z78(n74.DATA_ERR, new i1((byte) 3)), new z78(n74.INVALID_STATE_ERR, new i1((byte) 10)), new z78(n74.ENCODING_ERR, new i1((byte) 4)), new z78(n74.NETWORK_ERR, new i1((byte) 12)), new z78(n74.NOT_ALLOWED_ERR, new i1((byte) 14)), new z78(n74.NOT_SUPPORTED_ERR, new i1((byte) 17)), new z78(n74.SECURITY_ERR, new i1((byte) 22)), new z78(n74.TIMEOUT_ERR, new i1((byte) 24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ss6.b(12));
        ss6.d(linkedHashMap, z78VarArr);
        a = linkedHashMap;
    }
}
