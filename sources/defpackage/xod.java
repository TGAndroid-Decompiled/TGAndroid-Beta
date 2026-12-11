package defpackage;

import java.util.Arrays;
public enum xod {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);
    
    public static final gwd c;
    public final int a;

    static {
        xod[] values;
        jq jqVar = new jq((byte) 19, false);
        jqVar.c = new Object[8];
        jqVar.b = 0;
        for (xod xodVar : values()) {
            Integer valueOf = Integer.valueOf(xodVar.a);
            Object[] objArr = (Object[]) jqVar.c;
            int length = objArr.length;
            int i = (jqVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                jqVar.c = objArr;
            }
            int i2 = jqVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = xodVar;
            jqVar.b = i2 + 1;
        }
        zsd zsdVar = (zsd) jqVar.d;
        if (zsdVar == null) {
            gwd c2 = gwd.c(jqVar.b, (Object[]) jqVar.c, jqVar);
            zsd zsdVar2 = (zsd) jqVar.d;
            if (zsdVar2 == null) {
                c = c2;
                return;
            }
            throw zsdVar2.a();
        }
        throw zsdVar.a();
    }

    xod(int i) {
        this.a = i;
    }
}
