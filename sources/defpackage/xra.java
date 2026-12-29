package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class xra extends bh9 {
    public final Context c;
    public final int d;
    public final ule e;
    public final wra f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public kqa r;
    public final nsa s;

    public xra(nsa nsaVar, Context context, int i, ule uleVar) {
        this.s = nsaVar;
        this.c = context;
        this.d = i;
        this.e = uleVar;
        this.f = new wra(this, i, uleVar);
        E();
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            dc7 dc7Var = (dc7) arrayList2.get(i2);
            if (dc7Var.X != i) {
                int i3 = dc7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = fj6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                dc7 dc7Var2 = new dc7(this.d, tL_message, false, false);
                dc7Var2.D = 10;
                dc7Var2.U = vb2.b;
                dc7Var2.l0 = true;
                arrayList.add(dc7Var2);
                i = dc7Var.X;
            }
            arrayList.add(dc7Var);
        }
    }

    @Override
    public final int b() {
        return this.n.size();
    }

    @Override
    public final int d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                return vb2.c((dc7) arrayList.get(i)).ordinal();
            }
        }
        vb2 vb2Var = vb2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                dc7 dc7Var = (dc7) arrayList.get(i);
                vb2 vb2Var = vb2.P[ci9Var.f];
                vb2 vb2Var2 = vb2.a;
                View view = ci9Var.a;
                if (vb2Var == vb2Var2) {
                    ((pd2) view).O3(dc7Var, null, false, false, false);
                } else {
                    ((pm1) view).setMessageObject(dc7Var);
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        vb2 vb2Var = vb2.P[i];
        if (vb2Var == vb2.a) {
            zt0 zt0Var = new zt0(this.c, this.d, false, null, this.e);
            zt0Var.setDelegate(this.f);
            return new ci9(zt0Var);
        }
        return new ci9(pm1.z(this.c, vb2Var, false, this.e));
    }
}
