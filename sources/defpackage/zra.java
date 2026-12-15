package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class zra extends cg9 {
    public final Context c;
    public final int d;
    public final yxb e;
    public final xra f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public tpa r;
    public final qsa s;

    public zra(qsa qsaVar, Context context, int i, yxb yxbVar) {
        this.s = qsaVar;
        this.c = context;
        this.d = i;
        this.e = yxbVar;
        this.f = new xra(this, i, yxbVar);
        E();
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            ab7 ab7Var = (ab7) c.get(i2);
            if (ab7Var.X != i) {
                int i3 = ab7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = hi6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                ab7 ab7Var2 = new ab7(this.d, tL_message, false, false);
                ab7Var2.D = 10;
                ab7Var2.U = bc2.b;
                ab7Var2.l0 = true;
                arrayList.add(ab7Var2);
                i = ab7Var.X;
            }
            arrayList.add(ab7Var);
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
                return bc2.c((ab7) arrayList.get(i)).ordinal();
            }
        }
        bc2 bc2Var = bc2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ab7 ab7Var = (ab7) arrayList.get(i);
                bc2 bc2Var = bc2.M[eh9Var.f];
                bc2 bc2Var2 = bc2.a;
                View view = eh9Var.a;
                if (bc2Var == bc2Var2) {
                    ((yd2) view).B3(ab7Var, null, false, false, false, false);
                } else {
                    ((lm1) view).setMessageObject(ab7Var);
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        bc2 bc2Var = bc2.M[i];
        if (bc2Var == bc2.a) {
            yra yraVar = new yra(this.c, this.d, false, null, this.e);
            yraVar.setDelegate(this.f);
            return new eh9(yraVar);
        }
        return new eh9(lm1.D(this.c, bc2Var, false, this.e));
    }
}
