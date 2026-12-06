package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
public abstract class w8b extends v8b {
    public final int w;
    public final l9b x;

    public w8b(l9b l9bVar, Context context, int i, int i2, rg0 rg0Var) {
        super(context, i2, rg0Var, null);
        this.x = l9bVar;
        this.w = i;
    }

    @Override
    public final void b(x8b x8bVar) {
        int i;
        l9b l9bVar = this.x;
        i = ((e) l9bVar).classGuid;
        x8bVar.a(this.w, i, l9bVar.a.stats_dc, new dq1(l9bVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            sg0 sg0Var = this.b;
            if (sg0Var.u0.H) {
                long selectedDate = sg0Var.getSelectedDate();
                x8b x8bVar = this.r;
                if (this.s == 4) {
                    x8bVar.e = new wxa(x8bVar.d, selectedDate);
                    g(false);
                } else if (x8bVar.g == null) {
                } else {
                    l9b l9bVar = this.x;
                    l9bVar.c0();
                    String str = this.r.g + "_" + selectedDate;
                    vl1 vl1Var = (vl1) l9bVar.V.i(str);
                    if (vl1Var != null) {
                        this.r.e = vl1Var;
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
                    l9bVar.Z = obj;
                    l9bVar.T.getClass();
                    obj.a = RecyclerView.S(this);
                    sg0Var.u0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_loadAsyncGraph, new ju8(this, str, obj, (byte) 22), null, null, 0, l9bVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) l9bVar).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i);
                }
            }
        }
    }

    @Override
    public final void f() {
        this.x.c0();
    }
}
