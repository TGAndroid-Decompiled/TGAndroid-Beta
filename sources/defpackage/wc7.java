package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public final class wc7 extends r9b {
    public final xc7 w;

    public wc7(xc7 xc7Var, Context context, int i, wg0 wg0Var, iwb iwbVar) {
        super(context, i, wg0Var, iwbVar);
        this.w = xc7Var;
    }

    @Override
    public final void c() {
        int i;
        int i2;
        int i3;
        zc7 zc7Var = this.w.d;
        if (this.r.c <= 0) {
            performClick();
            xg0 xg0Var = this.b;
            if (xg0Var.u0.H) {
                long selectedDate = xg0Var.getSelectedDate();
                t9b t9bVar = this.r;
                if (this.s == 4) {
                    t9bVar.e = new sya(t9bVar.d, selectedDate);
                    g(false);
                } else if (t9bVar.g == null) {
                } else {
                    f();
                    String str = this.r.g + "_" + selectedDate;
                    am1 am1Var = (am1) zc7Var.w.i(str);
                    if (am1Var != null) {
                        this.r.e = am1Var;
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
                    zc7Var.x = obj;
                    zc7Var.f.getClass();
                    obj.a = RecyclerView.S(this);
                    xg0Var.u0.d(true, false);
                    i = ((e) zc7Var).currentAccount;
                    int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tL_loadAsyncGraph, new zb5(this, str, obj, (byte) 15), null, null, 0, zc7Var.a.stats_dc, 1, true);
                    i2 = ((e) zc7Var).currentAccount;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i3 = ((e) zc7Var).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i3);
                }
            }
        }
    }

    @Override
    public final void f() {
        zc7 zc7Var = this.w.d;
        gab gabVar = zc7Var.x;
        if (gabVar != null) {
            gabVar.b = true;
        }
        int childCount = zc7Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zc7Var.f.getChildAt(i);
            if (childAt instanceof r9b) {
                ((r9b) childAt).b.u0.d(false, true);
            }
        }
    }
}
