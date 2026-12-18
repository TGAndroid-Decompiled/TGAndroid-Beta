package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class wsc extends k01 {
    public static final int W1 = 0;
    public final long R1;
    public final ys9 S1;
    public final vsc T1;
    public final vsc U1;
    public zb V1;

    public wsc(Activity activity, int i, long j, ys9 ys9Var, f6c f6cVar) {
        super(2, f6cVar, (Context) activity, false);
        vsc vscVar = new vsc(this, true);
        this.T1 = vscVar;
        this.U1 = new vsc(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = ys9Var;
        D();
        float f = this.v0 / cm.p;
        this.n1.w().a(1, 2131232110).setContentDescription(on6.M0(2131752000, null));
        this.n1.setActionBarMenuOnItemClick(new h39(this, (byte) 26));
        tg5 tg5Var = new tg5(3);
        tg5Var.O = new ws0(this, (byte) 20);
        this.m1.setLayoutManager(tg5Var);
        this.m1.setPadding(cm.M(8.0f) + this.v0, 0, cm.M(8.0f) + this.v0, cm.M(80.0f));
        this.m1.setItemSelectorColorProvider(new nhc((byte) 13));
        this.m1.setOnItemClickListener(new t6c(this, (byte) 11));
        this.m1.l(new kgb(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(activity);
        m7c.h(j6c.b5, f6cVar, frameLayout);
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.i(on6.M0(2131747437, null), false, true);
        f71Var.setOnClickListener(new wya(this, (byte) 29));
        float f2 = f + 16.0f;
        frameLayout.addView(f71Var, zdf.d(-1, 48.0f, 119, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, zdf.e(-1, -2, 87));
        this.V1.O(false);
        vscVar.a();
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        zb zbVar = new zb(this, bn9Var, getContext(), this.a, new bhb(this, (byte) 12), this.K0, (byte) 6);
        this.V1 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131749296, null);
    }

    public final void T0() {
        int i = 0;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i < bn9Var.getChildCount()) {
                if (bn9Var.getChildAt(i) instanceof js4) {
                    vsc vscVar = this.T1;
                    if (vscVar.e) {
                        vscVar = this.U1;
                    }
                    vscVar.a();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void dismiss() {
        vsc vscVar = this.T1;
        if (vscVar.f >= 0) {
            ConnectionsManager.getInstance(vscVar.g.a).cancelRequest(vscVar.f, true);
            vscVar.f = -1;
        }
        vsc vscVar2 = this.U1;
        if (vscVar2.f >= 0) {
            ConnectionsManager.getInstance(vscVar2.g.a).cancelRequest(vscVar2.f, true);
            vscVar2.f = -1;
        }
        super.dismiss();
    }
}
