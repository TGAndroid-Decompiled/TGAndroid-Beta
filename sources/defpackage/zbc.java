package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zbc implements yjc {
    public final byte a;
    public final ncc b;
    public final ckc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public zbc(ncc nccVar, ckc ckcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = nccVar;
        this.c = ckcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743542;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        ckc ckcVar = this.c;
        ncc nccVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    ckcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                nccVar.L(j, false);
                rt7 e = rt7.e();
                if (bool.booleanValue()) {
                    i = 2131743543;
                }
                e.k(298, 1, ag6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    ckcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                nccVar.L(j, false);
                rt7 e2 = rt7.e();
                if (bool2.booleanValue()) {
                    i = 2131743543;
                }
                e2.k(298, 1, ag6.M0(i, null));
                return;
        }
    }
}
