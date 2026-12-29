package defpackage;

import org.telegram.ui.Wallet.c;
public final class yuf implements pbf {
    public final byte a;
    public final gvf b;
    public final c c;
    public final long d;

    public yuf(gvf gvfVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = gvfVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final gvf gvfVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final ubf ubfVar = (ubf) obj3;
                k2d k2dVar = gvfVar.f;
                String str2 = gvfVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = gvfVar.v0();
                }
                this.c.u0(k2dVar, str2, this.d, str, bArr, null, gvfVar.n, new ubf() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        ubf ubfVar2 = ubfVar;
                        gvf gvfVar2 = gvfVar;
                        String str3 = (String) obj4;
                        gvfVar2.getClass();
                        switch (b2) {
                            case 0:
                                ubfVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                ubfVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new xuf(gvfVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final ubf ubfVar2 = (ubf) obj3;
                k2d k2dVar2 = gvfVar.f;
                String str4 = gvfVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = gvfVar.v0();
                }
                String str5 = gvfVar.n;
                ubf ubfVar3 = new ubf() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        ubf ubfVar22 = ubfVar2;
                        gvf gvfVar2 = gvfVar;
                        String str32 = (String) obj4;
                        gvfVar2.getClass();
                        switch (b2) {
                            case 0:
                                ubfVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                ubfVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    gvfVar2.fragmentView.postDelayed(new uuf(gvfVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                xuf xufVar = new xuf(gvfVar, (byte) 3);
                this.c.u0(k2dVar2, str4, this.d, str3, bArr, null, str5, ubfVar3, xufVar);
                return;
        }
    }
}
