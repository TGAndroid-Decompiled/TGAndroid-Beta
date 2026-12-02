package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class za7 extends z6b {
    public final ab7 w;

    public za7(ab7 ab7Var, Context context, int i, lg0 lg0Var, stb stbVar) {
        super(context, i, lg0Var, stbVar);
        this.w = ab7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        cb7 cb7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            mg0 mg0Var = this.b;
            if (mg0Var.u0.H) {
                long selectedDate = mg0Var.getSelectedDate();
                b7b b7bVar = this.r;
                if (this.s == 4) {
                    b7bVar.e = new awa(b7bVar.d, selectedDate);
                    g(false);
                } else if (b7bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    pl1 pl1Var = (pl1) cb7Var.w.i(str);
                    if (pl1Var != null) {
                        this.r.e = pl1Var;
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
                    cb7Var.x = obj;
                    cb7Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    mg0Var.u0.d(true, false);
                    i = ((e) cb7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new fa5(this, str, obj, (byte) 15), null, null, 0, cb7Var.a.stats_dc, 1, true);
                    i2 = ((e) cb7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) cb7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        cb7 cb7Var = this.w.d;
        o7b o7bVar = cb7Var.x;
        if (o7bVar != null) {
            o7bVar.b = true;
        }
        int childCount = cb7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cb7Var.f.getChildAt(i);
            if (childAt instanceof z6b) {
                ((z6b) childAt).b.u0.d(false, true);
            }
        }
    }
}
