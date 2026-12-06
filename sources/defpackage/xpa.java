package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class xpa extends be9 {
    public final Context c;
    public final int d;
    public final nvb e;
    public final vpa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public tna r;
    public final oqa s;

    public xpa(oqa oqaVar, Context context, int i, nvb nvbVar) {
        this.s = oqaVar;
        this.c = context;
        this.d = i;
        this.e = nvbVar;
        this.f = new vpa(this, i, nvbVar);
        E();
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            k97 k97Var = (k97) c.get(i2);
            if (k97Var.X != i) {
                int i3 = k97Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = fg6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                k97 k97Var2 = new k97(this.d, tL_message, false, false);
                k97Var2.D = 10;
                k97Var2.U = 1;
                k97Var2.l0 = true;
                arrayList.add(k97Var2);
                i = k97Var.X;
            }
            arrayList.add(k97Var);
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
                return ((k97) arrayList.get(i)).U;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                k97 k97Var = (k97) arrayList.get(i);
                int i2 = ef9Var.f;
                View view = ef9Var.a;
                if (i2 == 0) {
                    ((qd2) view).w3(k97Var, null, false, false, false, false);
                } else {
                    ((km1) view).setMessageObject(k97Var);
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            wpa wpaVar = new wpa(this.c, this.d, false, null, this.e);
            wpaVar.setDelegate(this.f);
            return new ef9(wpaVar);
        }
        return new ef9(new km1(this.e, this.c, false));
    }
}
