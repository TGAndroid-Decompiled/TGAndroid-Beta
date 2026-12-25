package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.ui.ActionBar.e;
public abstract class yjb extends xjb {
    public final int w;
    public final mkb x;

    public yjb(mkb mkbVar, Context context, int i, int i2, ii0 ii0Var) {
        super(context, i2, ii0Var, null);
        this.x = mkbVar;
        this.w = i;
    }

    @Override
    public final void b(zjb zjbVar) {
        int i;
        mkb mkbVar = this.x;
        i = ((e) mkbVar).classGuid;
        zjbVar.a(this.w, i, mkbVar.a.stats_dc, new wr1(mkbVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            ji0 ji0Var = this.b;
            if (ji0Var.x0.K) {
                long selectedDate = ji0Var.getSelectedDate();
                zjb zjbVar = this.r;
                if (this.s == 4) {
                    zjbVar.e = new u8b(zjbVar.d, selectedDate);
                    g(false);
                } else if (zjbVar.g == null) {
                } else {
                    mkb mkbVar = this.x;
                    mkbVar.j0();
                    String str = this.r.g + "_" + selectedDate;
                    sn1 sn1Var = (sn1) mkbVar.Y.j(str);
                    if (sn1Var != null) {
                        this.r.e = sn1Var;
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
                    mkbVar.c0 = obj;
                    mkbVar.W.getClass();
                    obj.a = RecyclerView.U(this);
                    ji0Var.x0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stats_loadAsyncGraph, new q39(this, str, obj, (byte) 23), null, null, 0, mkbVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) mkbVar).classGuid;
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
