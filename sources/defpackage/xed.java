package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class xed implements tvc {
    public final byte a;
    public final ffd b;
    public final c c;
    public final long d;

    public xed(ffd ffdVar, c cVar, long j, byte b) {
        this.a = b;
        this.b = ffdVar;
        this.c = cVar;
        this.d = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        byte[] bArr = null;
        final ffd ffdVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                final yvc yvcVar = (yvc) obj3;
                TLRPC.User user = ffdVar.f;
                String str2 = ffdVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = ffdVar.u0();
                }
                this.c.r0(user, str2, this.d, str, bArr, null, ffdVar.n, new yvc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        yvc yvcVar2 = yvcVar;
                        ffd ffdVar2 = ffdVar;
                        String str3 = (String) obj4;
                        ffdVar2.getClass();
                        switch (b2) {
                            case 0:
                                yvcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                yvcVar2.a(str3);
                                if (!c.N(str3) && str3 == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                }, new wed(ffdVar, (byte) 2));
                return;
            default:
                String str3 = (String) obj;
                final yvc yvcVar2 = (yvc) obj3;
                TLRPC.User user2 = ffdVar.f;
                String str4 = ffdVar.h;
                if (((Boolean) obj2).booleanValue()) {
                    bArr = ffdVar.u0();
                }
                String str5 = ffdVar.n;
                yvc yvcVar3 = new yvc() {
                    @Override
                    public final void a(Object obj4) {
                        byte b2 = r3;
                        yvc yvcVar22 = yvcVar2;
                        ffd ffdVar2 = ffdVar;
                        String str32 = (String) obj4;
                        ffdVar2.getClass();
                        switch (b2) {
                            case 0:
                                yvcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                            default:
                                yvcVar22.a(str32);
                                if (!c.N(str32) && str32 == null) {
                                    ffdVar2.fragmentView.postDelayed(new ted(ffdVar2, (byte) 4), 220L);
                                    return;
                                }
                                return;
                        }
                    }
                };
                wed wedVar = new wed(ffdVar, (byte) 3);
                this.c.r0(user2, str4, this.d, str3, bArr, null, str5, yvcVar3, wedVar);
                return;
        }
    }
}
