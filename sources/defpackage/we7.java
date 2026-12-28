package defpackage;

import org.telegram.tgnet.TLObject;
public final class we7 implements d8f {
    public final byte a = 2;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public we7(int i, String str, boolean[] zArr, ma5 ma5Var, qzc qzcVar, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = ma5Var;
        this.f = qzcVar;
        this.g = str2;
    }

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                oqb[] oqbVarArr = (oqb[]) this.e;
                qzc qzcVar = (qzc) this.f;
                int i = this.c;
                ve7 ve7Var = (ve7) this.g;
                oqb oqbVar = (oqb) obj;
                if (!zArr[0]) {
                    oqbVarArr[0] = oqbVar;
                    if (oqbVar == null) {
                        rzc c2 = gj7Var.c2(qzcVar.id);
                        if (c2 == null) {
                            if (!zArr[0]) {
                                gj7Var.k3(qzcVar, i, true, new bg7(zArr, oqbVarArr, ve7Var, (byte) 0));
                                return;
                            }
                            return;
                        }
                        oqbVarArr[0] = c2.bot_info;
                        ve7Var.run();
                        return;
                    }
                    ve7Var.run();
                    return;
                }
                return;
            case 1:
                gj7 gj7Var2 = (gj7) this.b;
                kcd kcdVar = (kcd) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                tub tubVar = (tub) this.f;
                o28 o28Var = (o28) this.g;
                kcd kcdVar2 = (kcd) obj;
                gj7Var2.getClass();
                if (kcdVar2 != null) {
                    kcdVar.missing_invitees.addAll(kcdVar2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!kcdVar.missing_invitees.isEmpty()) {
                        nm.h3(new jy6((Object) gj7Var2, (Object) tubVar, (Object) kcdVar, (byte) 2));
                    }
                    if (o28Var != null) {
                        o28Var.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                ma5 ma5Var = (ma5) this.e;
                qzc qzcVar2 = (qzc) this.f;
                String str2 = (String) this.g;
                if (((Boolean) obj).booleanValue()) {
                    h7f.g().edit().putBoolean(h7f.d(i4, str).concat("_accepted"), true).apply();
                    return;
                } else if (!zArr2[0] && ma5Var.m) {
                    h7f.h(i4, str, qzcVar2.id);
                    f7f.j(f7f.k(), "WALLET_SEND_UNCERTAIN");
                    return;
                } else {
                    h7f.a(i4, str);
                    h50.w(ki6.a0(null, null, 2131750425, str2), f7f.k(), 2131624012, 36);
                    return;
                }
        }
    }

    public we7(gj7 gj7Var, kcd kcdVar, int[] iArr, int i, tub tubVar, o28 o28Var) {
        this.b = gj7Var;
        this.d = kcdVar;
        this.e = iArr;
        this.c = i;
        this.f = tubVar;
        this.g = o28Var;
    }

    public we7(gj7 gj7Var, boolean[] zArr, oqb[] oqbVarArr, qzc qzcVar, int i, ve7 ve7Var) {
        this.b = gj7Var;
        this.d = zArr;
        this.e = oqbVarArr;
        this.f = qzcVar;
        this.c = i;
        this.g = ve7Var;
    }
}
