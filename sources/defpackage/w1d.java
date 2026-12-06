package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class w1d implements hkc {
    public final byte a;
    public final e2d b;
    public final c c;
    public final long d;

    public w1d(e2d e2dVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = e2dVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final e2d e2dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final mkc mkcVar = (mkc) obj3;
                TLRPC.User user = e2dVar.f;
                String str2 = e2dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = e2dVar.n0();
                }
                this.c.q0(user, str2, this.d, str, bArr, null, e2dVar.n, new mkc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        mkc mkcVar2 = mkcVar;
                        e2d e2dVar2 = e2dVar;
                        String str3 = (String) obj4;
                        e2dVar2.getClass();
                        switch (b2) {
                            case 0:
                                mkcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                mkcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new v1d(e2dVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final mkc mkcVar2 = (mkc) obj3;
                TLRPC.User user2 = e2dVar.f;
                String str4 = e2dVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = e2dVar.n0();
                }
                String str5 = e2dVar.n;
                mkc mkcVar3 = new mkc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        mkc mkcVar22 = mkcVar2;
                        e2d e2dVar2 = e2dVar;
                        String str32 = (String) obj4;
                        e2dVar2.getClass();
                        switch (b2) {
                            case 0:
                                mkcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                mkcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    e2dVar2.fragmentView.postDelayed(new s1d(e2dVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                v1d v1dVar = new v1d(e2dVar, (byte) 3);
                this.c.q0(user2, str4, this.d, str3, bArr, null, str5, mkcVar3, v1dVar);
                return;
        }
    }
}
