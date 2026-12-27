package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wi1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final krd d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public wi1(int i, d01 d01Var, krd krdVar, LinearLayout linearLayout, long j, Context context, j2c j2cVar) {
        this.b = i;
        this.c = d01Var;
        this.d = krdVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = j2cVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        hl hlVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                j2c j2cVar = (j2c) obj3;
                d01 d01Var = (d01) obj2;
                dm7 dm7Var = (dm7) obj;
                if (j2cVar.revoked) {
                    int i = this.b;
                    TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j2cVar.bot_id));
                    if (b2 != null) {
                        kq7.w1(i).k3(b2, 0, true, new yi1(d01Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                dm7Var.run();
                return;
            case 1:
                d01 d01Var2 = (d01) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                j2c j2cVar2 = (j2c) obj3;
                int i2 = this.b;
                bw0 g = bw0.g(i2);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, mfe.h(i2).f());
                ViewGroup viewGroup = d01Var2.b;
                krd krdVar = this.d;
                y66 y66Var = new y66(viewGroup, krdVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (yg2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    if (j == this.e) {
                        z = true;
                    } else {
                        z = false;
                    }
                    krd krdVar2 = krdVar;
                    boolean z2 = z;
                    j2c j2cVar3 = j2cVar2;
                    krdVar = krdVar2;
                    y66Var.f(tLObject, z2, new cg(i2, j, d01Var2, j2cVar3, krdVar2, this.f));
                    j2cVar2 = j2cVar3;
                    i3 = i4;
                }
                y66Var.t = false;
                y66Var.s = (short) 0;
                y66Var.Y(5);
                y66Var.d0(an.M(24.0f), 0.0f);
                y66Var.c0();
                return;
            default:
                jk7 jk7Var = (jk7) obj3;
                qhe qheVar = (qhe) obj;
                if (((rx1) obj2) != null && jk7Var.q1.h0) {
                    int i5 = this.b;
                    if (kq7.w1(i5).B2()) {
                        i5.b(i5);
                        return;
                    }
                    sgb v = sgb.v(i5, false);
                    if (v.e) {
                        hlVar = hl.m(v.m());
                    } else {
                        hlVar = null;
                    }
                    if (!jk7Var.l1 && (hlVar == null || hlVar.b < jk7Var.u1.b)) {
                        long a = jk7Var.u1.a();
                        long j2 = this.e;
                        new lib(this.f, this.d, a, 13, jx4.h(i5, j2), null, j2).show();
                        return;
                    }
                    qheVar.a(new kk7(jk7Var.u1, jk7Var.v1));
                    jk7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public wi1(jk7 jk7Var, rx1 rx1Var, int i, Context context, krd krdVar, long j, qhe qheVar) {
        this.h = jk7Var;
        this.c = rx1Var;
        this.b = i;
        this.f = context;
        this.d = krdVar;
        this.e = j;
        this.n = qheVar;
    }

    public wi1(j2c j2cVar, int i, d01 d01Var, Context context, long j, krd krdVar, dm7 dm7Var) {
        this.h = j2cVar;
        this.b = i;
        this.c = d01Var;
        this.f = context;
        this.e = j;
        this.d = krdVar;
        this.n = dm7Var;
    }
}
