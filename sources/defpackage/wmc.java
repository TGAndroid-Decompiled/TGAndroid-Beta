package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class wmc extends sz0 {
    public static final int T1 = 0;
    public final long O1;
    public final wn9 P1;
    public final vmc Q1;
    public final vmc R1;
    public zb S1;

    public wmc(Activity activity, int i, long j, wn9 wn9Var, k0c k0cVar) {
        super(2, k0cVar, (Context) activity, false);
        vmc vmcVar = new vmc(this, true);
        this.Q1 = vmcVar;
        this.R1 = new vmc(this, false);
        this.a = i;
        this.O1 = j;
        this.P1 = wn9Var;
        F();
        float f = this.s0 / bm.p;
        this.k1.w().a(1, 2131232110).setContentDescription(wi6.M0(2131751997, null));
        this.k1.setActionBarMenuOnItemClick(new ey8(this, (byte) 26));
        jc5 jc5Var = new jc5(3);
        jc5Var.O = new es0(this, (byte) 20);
        this.j1.setLayoutManager(jc5Var);
        this.j1.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, bm.M(80.0f));
        this.j1.setItemSelectorColorProvider(new xhc((byte) 7));
        this.j1.setOnItemClickListener(new ztb(this, (byte) 11));
        this.j1.l(new kab(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(activity);
        r1c.h(p0c.b5, k0cVar, frameLayout);
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.i(wi6.M0(2131747424, null), false, true);
        l61Var.setOnClickListener(new umc(this, (byte) 0));
        float f2 = f + 16.0f;
        frameLayout.addView(l61Var, o6f.d(-1, 48.0f, 119, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, o6f.e(-1, -2, 87));
        this.S1.O(false);
        vmcVar.a();
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        zb zbVar = new zb(this, bi9Var, getContext(), this.a, new bbb(this, (byte) 12), this.H0, (byte) 6);
        this.S1 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131749283, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i < bi9Var.getChildCount()) {
                if (bi9Var.getChildAt(i) instanceof po4) {
                    vmc vmcVar = this.Q1;
                    if (vmcVar.e) {
                        vmcVar = this.R1;
                    }
                    vmcVar.a();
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
        vmc vmcVar = this.Q1;
        if (vmcVar.f >= 0) {
            ConnectionsManager.getInstance(vmcVar.g.a).cancelRequest(vmcVar.f, true);
            vmcVar.f = -1;
        }
        vmc vmcVar2 = this.R1;
        if (vmcVar2.f >= 0) {
            ConnectionsManager.getInstance(vmcVar2.g.a).cancelRequest(vmcVar2.f, true);
            vmcVar2.f = -1;
        }
        super.dismiss();
    }
}
