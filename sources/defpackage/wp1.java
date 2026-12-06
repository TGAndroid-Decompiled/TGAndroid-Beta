package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class wp1 implements td, rd9, e05 {
    public final byte a;
    public final long b;
    public final ut7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public wp1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (ut7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        m2b m2bVar = (m2b) this.c;
        f05 f05Var = (f05) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        dk dkVar = (dk) this.f;
        m2bVar.getClass();
        if (f05Var.B1) {
            return;
        }
        m2bVar.b2.setLoading(true);
        f05Var.A0(true);
        x4b u = x4b.u(m2bVar.a, dkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new eza(m2bVar, f05Var, dkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    @Override
    public final void c(final float r18, final float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp1.c(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) ut7Var).F9((TLRPC.TL_game) obj3, (k97) obj2, (String) obj, this.b);
                return;
            case 1:
            default:
                d9c d9cVar = (d9c) ut7Var;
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
                            d9cVar.k(0L, false);
                        }
                    } else {
                        d9cVar.l0.addAll(hashSet);
                        d9cVar.n();
                        h41.b0(d9cVar.s).U(fg6.J0(hashSet.size(), "TopicsDeleted"), false, new b89(d9cVar, hashSet, arrayList, j, (byte) 17), new x0c(d9cVar, arrayList, ucVar)).j();
                        wdVar.dismiss();
                        return;
                    }
                }
            case 2:
                ((m2b) ut7Var).e1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], wdVar.j(i, true, true), (z05) obj);
                return;
        }
    }

    public wp1(m2b m2bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, z05 z05Var) {
        this.a = (byte) 2;
        this.c = m2bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = z05Var;
    }

    public wp1(d9c d9cVar, ArrayList arrayList, long j, HashSet hashSet, uc ucVar) {
        this.a = (byte) 4;
        this.c = d9cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = ucVar;
    }

    public wp1(gw1 gw1Var, TLRPC.TL_game tL_game, k97 k97Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = k97Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
