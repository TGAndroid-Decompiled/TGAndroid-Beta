package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class x3b extends f4b {
    public final int w;
    public final t4b x;

    public x3b(a4b a4bVar, Context context, int i, int i2, gh0 gh0Var) {
        super(context, i2, gh0Var, null);
        this.x = a4bVar.h0;
        this.w = i;
    }

    @Override
    public final void b(g4b g4bVar) {
        int i;
        t4b t4bVar = this.x;
        i = ((e) t4bVar).classGuid;
        g4bVar.a(this.w, i, t4bVar.a.stats_dc, new qp1(t4bVar, this.r, (byte) 1));
    }

    @Override
    public final void c() {
        int i;
        if (this.r.c <= 0) {
            performClick();
            hh0 hh0Var = this.b;
            if (hh0Var.x0.K) {
                long selectedDate = hh0Var.getSelectedDate();
                g4b g4bVar = this.r;
                if (this.s == 4) {
                    g4bVar.e = new nta(g4bVar.d, selectedDate);
                    g(false);
                } else if (g4bVar.g == null) {
                } else {
                    t4b t4bVar = this.x;
                    t4bVar.j0();
                    String str = this.r.g + "_" + selectedDate;
                    ll1 ll1Var = (ll1) t4bVar.Y.j(str);
                    if (ll1Var != null) {
                        this.r.e = ll1Var;
                        g(false);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.token = this.r.g;
                    if (selectedDate != 0) {
                        tLMethod.x = selectedDate;
                        tLMethod.flags |= 1;
                    }
                    ?? obj = new Object();
                    t4bVar.c0 = obj;
                    t4bVar.W.getClass();
                    obj.a = RecyclerView.U(this);
                    hh0Var.x0.d(true, false);
                    int i2 = this.w;
                    int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new z78(this, str, (Object) obj, (byte) 25), null, null, 0, t4bVar.a.stats_dc, 1, true);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                    i = ((e) t4bVar).classGuid;
                    connectionsManager.bindRequestToGuid(sendRequest, i);
                }
            }
        }
    }

    @Override
    public final void f() {
        this.x.j0();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(ave.v0(null, ave.X5, false));
        }
        super.onDraw(canvas);
    }
}
