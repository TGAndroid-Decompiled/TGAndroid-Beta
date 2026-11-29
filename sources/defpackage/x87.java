package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class x87 extends a4b {
    public final y87 w;

    public x87(y87 y87Var, Context context, int i, og0 og0Var, wqb wqbVar) {
        super(context, i, og0Var, wqbVar);
        this.w = y87Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        a97 a97Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            pg0 pg0Var = this.b;
            if (pg0Var.u0.H) {
                long selectedDate = pg0Var.getSelectedDate();
                c4b c4bVar = this.r;
                if (this.s == 4) {
                    c4bVar.e = new dta(c4bVar.d, selectedDate);
                    g(false);
                } else if (c4bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    ol1 ol1Var = (ol1) a97Var.w.f(str);
                    if (ol1Var != null) {
                        this.r.e = ol1Var;
                        g(false);
                        return;
                    }
                    TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
                    tL_loadAsyncGraph.token = this.r.g;
                    if (selectedDate != 0) {
                        tL_loadAsyncGraph.x = selectedDate;
                        tL_loadAsyncGraph.flags |= 1;
                    }
                    ?? obj = new Object();
                    a97Var.x = obj;
                    a97Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    pg0Var.u0.d(true, false);
                    i = ((e) a97Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new e85(this, str, obj, (byte) 15), null, null, 0, a97Var.a.stats_dc, 1, true);
                    i2 = ((e) a97Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) a97Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        a97 a97Var = this.w.d;
        p4b p4bVar = a97Var.x;
        if (p4bVar != null) {
            p4bVar.b = true;
        }
        int childCount = a97Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a97Var.f.getChildAt(i);
            if (childAt instanceof a4b) {
                ((a4b) childAt).b.u0.d(false, true);
            }
        }
    }
}
