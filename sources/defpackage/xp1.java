package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class xp1 implements vd, sf9, z15 {
    public final byte a;
    public final long b;
    public final nv7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public xp1(gw1 gw1Var, TLRPC.TL_game tL_game, ab7 ab7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = ab7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        s4b s4bVar = (s4b) this.c;
        a25 a25Var = (a25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (a25Var.B1) {
            return;
        }
        s4bVar.b2.setLoading(true);
        a25Var.z0(true);
        d7b u = d7b.u(s4bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new h1b(s4bVar, a25Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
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
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) nv7Var).C9((TLRPC.TL_game) obj3, (ab7) obj2, (String) obj, this.b);
                return;
            case 3:
                ((s4b) nv7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (t25) obj);
                return;
            default:
                rbc rbcVar = (rbc) nv7Var;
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
                            rbcVar.k(0L, false);
                        }
                    } else {
                        rbcVar.l0.addAll(hashSet);
                        rbcVar.n();
                        m41.b0(rbcVar.s).U(hi6.J0(hashSet.size(), "TopicsDeleted"), false, new ba9(rbcVar, hashSet, arrayList, j, (byte) 17), new gsb(rbcVar, arrayList, vcVar)).j();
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

    public xp1(nv7 nv7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public xp1(s4b s4bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, t25 t25Var) {
        this.a = (byte) 3;
        this.c = s4bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = t25Var;
    }

    public xp1(rbc rbcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = rbcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
