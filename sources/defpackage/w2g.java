package defpackage;

import org.telegram.ui.Wallet.c;
public final class w2g implements tjf {
    public final byte a;
    public final e3g b;
    public final c c;
    public final long d;

    public w2g(e3g e3gVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = e3gVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final e3g e3gVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final yjf yjfVar = (yjf) obj3;
                s8d s8dVar = e3gVar.f;
                String str2 = e3gVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = e3gVar.u0();
                }
                this.c.u0(s8dVar, str2, this.d, str, bArr, null, e3gVar.n, new yjf() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        yjf yjfVar2 = yjfVar;
                        e3g e3gVar2 = e3gVar;
                        String str3 = (String) obj4;
                        e3gVar2.getClass();
                        switch (b2) {
                            case 0:
                                yjfVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                yjfVar2.a(str3);
                                if (!c.P(str3) && str3 == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new v2g(e3gVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final yjf yjfVar2 = (yjf) obj3;
                s8d s8dVar2 = e3gVar.f;
                String str4 = e3gVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = e3gVar.u0();
                }
                String str5 = e3gVar.n;
                yjf yjfVar3 = new yjf() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        yjf yjfVar22 = yjfVar2;
                        e3g e3gVar2 = e3gVar;
                        String str32 = (String) obj4;
                        e3gVar2.getClass();
                        switch (b2) {
                            case 0:
                                yjfVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                yjfVar22.a(str32);
                                if (!c.P(str32) && str32 == null) {
                                    e3gVar2.fragmentView.postDelayed(new s2g(e3gVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                v2g v2gVar = new v2g(e3gVar, (byte) 3);
                this.c.u0(s8dVar2, str4, this.d, str3, bArr, null, str5, yjfVar3, v2gVar);
                return;
        }
    }
}
