package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class vza extends an9 {
    public final Context c;
    public final int d;
    public final f6c e;
    public final tza f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public txa r;
    public final m0b s;

    public vza(m0b m0bVar, Context context, int i, f6c f6cVar) {
        this.s = m0bVar;
        this.c = context;
        this.d = i;
        this.e = f6cVar;
        this.f = new tza(this, i, f6cVar);
        E();
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.g1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ug7 ug7Var = (ug7) arrayList2.get(i2);
            if (ug7Var.X != i) {
                int i3 = ug7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = on6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                ug7 ug7Var2 = new ug7(this.d, tL_message, false, false);
                ug7Var2.D = 10;
                ug7Var2.U = ed2.b;
                ug7Var2.l0 = true;
                arrayList.add(ug7Var2);
                i = ug7Var.X;
            }
            arrayList.add(ug7Var);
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
                return ed2.c((ug7) arrayList.get(i)).ordinal();
            }
        }
        ed2 ed2Var = ed2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ug7 ug7Var = (ug7) arrayList.get(i);
                ed2 ed2Var = ed2.P[co9Var.f];
                ed2 ed2Var2 = ed2.a;
                View view = co9Var.a;
                if (ed2Var == ed2Var2) {
                    ((bf2) view).D3(ug7Var, null, false, false, false, false);
                } else {
                    ((hn1) view).setMessageObject(ug7Var);
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ed2 ed2Var = ed2.P[i];
        if (ed2Var == ed2.a) {
            uza uzaVar = new uza(this.c, this.d, false, null, this.e);
            uzaVar.setDelegate(this.f);
            return new co9(uzaVar);
        }
        return new co9(hn1.A(this.c, ed2Var, false, this.e));
    }
}
