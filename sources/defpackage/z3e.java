package defpackage;

import java.util.Arrays;
public enum z3e {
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
    
    public static final hbe c;
    public final int a;

    static {
        z3e[] values;
        lr lrVar = new lr((byte) 21, false);
        lrVar.c = new Object[8];
        lrVar.b = 0;
        for (z3e z3eVar : values()) {
            Integer valueOf = Integer.valueOf(z3eVar.a);
            Object[] objArr = (Object[]) lrVar.c;
            int length = objArr.length;
            int i = (lrVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                lrVar.c = objArr;
            }
            int i2 = lrVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = z3eVar;
            lrVar.b = i2 + 1;
        }
        z7e z7eVar = (z7e) lrVar.d;
        if (z7eVar == null) {
            hbe c2 = hbe.c(lrVar.b, (Object[]) lrVar.c, lrVar);
            z7e z7eVar2 = (z7e) lrVar.d;
            if (z7eVar2 == null) {
                c = c2;
                return;
            }
            throw z7eVar2.a();
        }
        throw z7eVar.a();
    }

    z3e(int i) {
        this.a = i;
    }
}
