package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x8e implements jhe {
    public final byte a;
    public final l9e b;
    public final nhe c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public x8e(l9e l9eVar, nhe nheVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = l9eVar;
        this.c = nheVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743395;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        nhe nheVar = this.c;
        l9e l9eVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    nheVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                l9eVar.M(j, false);
                e38 e = e38.e();
                if (bool.booleanValue()) {
                    i = 2131743396;
                }
                e.k(302, 1, qo6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    nheVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                l9eVar.M(j, false);
                e38 e2 = e38.e();
                if (bool2.booleanValue()) {
                    i = 2131743396;
                }
                e2.k(302, 1, qo6.M0(i, null));
                return;
        }
    }
}
