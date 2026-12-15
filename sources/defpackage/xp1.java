package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class xp1 implements vd, pf9, x15 {
    public final byte a;
    public final long b;
    public final kv7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public xp1(gw1 gw1Var, TLRPC.TL_game tL_game, xa7 xa7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = xa7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        p4b p4bVar = (p4b) this.c;
        y15 y15Var = (y15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (y15Var.B1) {
            return;
        }
        p4bVar.b2.setLoading(true);
        y15Var.z0(true);
        a7b u = a7b.u(p4bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new e1b(p4bVar, y15Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void g(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp1.g(float, float, int, android.view.View):void");
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) kv7Var).C9((TLRPC.TL_game) obj3, (xa7) obj2, (String) obj, this.b);
                return;
            case 3:
                ((p4b) kv7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (r25) obj);
                return;
            default:
                kbc kbcVar = (kbc) kv7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                vc vcVar = (vc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            kbcVar.k(0L, false);
                        }
                    } else {
                        kbcVar.l0.addAll(hashSet);
                        kbcVar.n();
                        m41.b0(kbcVar.s).U(fi6.J0(hashSet.size(), "TopicsDeleted"), false, new y99(kbcVar, hashSet, arrayList, j, (byte) 17), new zrb(kbcVar, arrayList, vcVar)).j();
                        deVar.dismiss();
                        return;
                    }
                }
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public xp1(kv7 kv7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public xp1(p4b p4bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, r25 r25Var) {
        this.a = (byte) 3;
        this.c = p4bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = r25Var;
    }

    public xp1(kbc kbcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = kbcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
