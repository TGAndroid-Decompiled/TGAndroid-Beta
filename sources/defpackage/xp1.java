package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class xp1 implements vd, vf9, c25 {
    public final byte a;
    public final long b;
    public final qv7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public xp1(gw1 gw1Var, TLRPC.TL_game tL_game, db7 db7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = gw1Var;
        this.d = tL_game;
        this.e = db7Var;
        this.f = str;
        this.b = j;
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        v4b v4bVar = (v4b) this.c;
        d25 d25Var = (d25) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        jk jkVar = (jk) this.f;
        if (d25Var.B1) {
            return;
        }
        v4bVar.b2.setLoading(true);
        d25Var.z0(true);
        g7b u = g7b.u(v4bVar.a, jkVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new k1b(v4bVar, d25Var, jkVar, tL_starGiftUnique, j, tL_textWithEntities, z));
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
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ((gw1) qv7Var).C9((TLRPC.TL_game) obj3, (db7) obj2, (String) obj, this.b);
                return;
            case 3:
                ((v4b) qv7Var).f1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], deVar.h(i, true, true), (w25) obj);
                return;
            default:
                vbc vbcVar = (vbc) qv7Var;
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
                            vbcVar.k(0L, false);
                        }
                    } else {
                        vbcVar.l0.addAll(hashSet);
                        vbcVar.n();
                        m41.b0(vbcVar.s).U(ki6.J0(hashSet.size(), "TopicsDeleted"), false, new ea9(vbcVar, hashSet, arrayList, j, (byte) 18), new cpb(vbcVar, arrayList, vcVar)).j();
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

    public xp1(qv7 qv7Var, Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    public xp1(v4b v4bVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, w25 w25Var) {
        this.a = (byte) 3;
        this.c = v4bVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = w25Var;
    }

    public xp1(vbc vbcVar, ArrayList arrayList, long j, HashSet hashSet, vc vcVar) {
        this.a = (byte) 5;
        this.c = vbcVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = vcVar;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
