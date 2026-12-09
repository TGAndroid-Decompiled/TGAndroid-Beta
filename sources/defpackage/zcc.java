package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zcc implements zkc {
    public final byte a;
    public final ndc b;
    public final dlc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public zcc(ndc ndcVar, dlc dlcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = ndcVar;
        this.c = dlcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743534;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        dlc dlcVar = this.c;
        ndc ndcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    dlcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                ndcVar.L(j, false);
                dv7 e = dv7.e();
                if (bool.booleanValue()) {
                    i = 2131743535;
                }
                e.k(298, 1, kh6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    dlcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                ndcVar.L(j, false);
                dv7 e2 = dv7.e();
                if (bool2.booleanValue()) {
                    i = 2131743535;
                }
                e2.k(298, 1, kh6.M0(i, null));
                return;
        }
    }
}
