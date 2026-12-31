package defpackage;

import java.util.Arrays;
public enum xog {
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
    
    public static final fwg c;
    public final int a;

    static {
        xog[] values;
        yq yqVar = new yq((byte) 24, false);
        yqVar.c = new Object[8];
        yqVar.b = 0;
        for (xog xogVar : values()) {
            Integer valueOf = Integer.valueOf(xogVar.a);
            Object[] objArr = (Object[]) yqVar.c;
            int length = objArr.length;
            int i = (yqVar.b + 1) << 1;
            if (i > length) {
                if (i > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i ? Integer.highestOneBit(i - 1) << 1 : length;
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                yqVar.c = objArr;
            }
            int i2 = yqVar.b;
            int i3 = i2 << 1;
            objArr[i3] = valueOf;
            objArr[i3 + 1] = xogVar;
            yqVar.b = i2 + 1;
        }
        xsg xsgVar = (xsg) yqVar.d;
        if (xsgVar == null) {
            fwg c2 = fwg.c(yqVar.b, (Object[]) yqVar.c, yqVar);
            xsg xsgVar2 = (xsg) yqVar.d;
            if (xsgVar2 == null) {
                c = c2;
                return;
            }
            throw xsgVar2.a();
        }
        throw xsgVar.a();
    }

    xog(int i) {
        this.a = i;
    }
}
