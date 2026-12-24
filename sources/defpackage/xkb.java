package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;
public abstract class xkb extends wkb {
    public final int w;
    public final llb x;

    public xkb(llb llbVar, Context context, int i, int i2, ii0 ii0Var) {
        super(context, i2, ii0Var, null);
        this.x = llbVar;
        this.w = i;
    }

    @Override
    public final void b(ykb ykbVar) {
        int i;
        llb llbVar = this.x;
        i = ((e) llbVar).classGuid;
        ykbVar.a(this.w, i, llbVar.a.stats_dc, new yr1(llbVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            ji0 ji0Var = this.b;
            if (ji0Var.x0.K) {
                long selectedDate = ji0Var.getSelectedDate();
                ykb ykbVar = this.r;
                if (this.s == 4) {
                    ykbVar.e = new t9b(ykbVar.d, selectedDate);
                    g(false);
                } else if (ykbVar.g == null) {
                } else {
                    llb llbVar = this.x;
                    llbVar.j0();
                    String str = this.r.g + "_" + selectedDate;
                    un1 un1Var = (un1) llbVar.Y.j(str);
                    if (un1Var != null) {
                        this.r.e = un1Var;
                        g(false);
                        return;
                    }
                    TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = new TLMethod_stats_loadAsyncGraph();
                    tLMethod_stats_loadAsyncGraph.token = this.r.g;
                    if (selectedDate != 0) {
                        tLMethod_stats_loadAsyncGraph.x = selectedDate;
                        tLMethod_stats_loadAsyncGraph.flags |= 1;
                    }
                    ?? obj = new Object();
                    llbVar.c0 = obj;
                    llbVar.W.getClass();
                    obj.a = RecyclerView.U(this);
                    ji0Var.x0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stats_loadAsyncGraph, new zi8(this, str, (Object) obj, (byte) 26), null, null, 0, llbVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) llbVar).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i);
                }
            }
        }
    }

    @Override
    public final void f() {
        this.x.j0();
    }
}
