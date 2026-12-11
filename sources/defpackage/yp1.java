package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yp1 implements ud, ne9, i15 {
    public final byte a;
    public final long b;
    public final nu7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yp1(hw1 hw1Var, TLRPC.TL_game tL_game, ca7 ca7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = hw1Var;
        this.d = tL_game;
        this.e = ca7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        d3b d3bVar = (d3b) this.c;
        j15 j15Var = (j15) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        ik ikVar = (ik) this.f;
        if (j15Var.B1) {
            return;
        }
        d3bVar.b2.setLoading(true);
        j15Var.A0(true);
        o5b u = o5b.u(d3bVar.a, ikVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new tza(d3bVar, j15Var, ikVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void c(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp1.c(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                ((hw1) nu7Var).G9((TLRPC.TL_game) obj3, (ca7) obj2, (String) obj, this.b);
                return;
            case 3:
                ((d3b) nu7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], ceVar.h(i, true, true), (d25) obj);
                return;
            default:
                r9c r9cVar = (r9c) nu7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                uc ucVar = (uc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 < size) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            r9cVar.k(0L, false);
                        }
                    } else {
                        r9cVar.l0.addAll(hashSet);
                        r9cVar.n();
                        m41.b0(r9cVar.s).U(jh6.J0(hashSet.size(), "TopicsDeleted"), false, new x89(r9cVar, hashSet, arrayList, j, (byte) 17), new nqb(r9cVar, arrayList, ucVar)).j();
                        ceVar.dismiss();
                        return;
                    }
                }
        }
    }

    public yp1(nu7 nu7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public yp1(d3b d3bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, d25 d25Var) {
        this.a = (byte) 3;
        this.c = d3bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = d25Var;
    }

    public yp1(r9c r9cVar, ArrayList arrayList, long j, HashSet hashSet, uc ucVar) {
        this.a = (byte) 5;
        this.c = r9cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = ucVar;
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
