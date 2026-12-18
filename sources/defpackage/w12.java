package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w12 extends fvc {
    public final int M1;
    public final rc7 N1;
    public final js4 O1;
    public final rkb P1;
    public final rkb Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final y12 U1;

    public w12(y12 y12Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = y12Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = j6c.U6;
        n0(j6c.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        C0(0.0f);
        G(i);
        this.z1 = false;
        this.A1 = false;
        rc7 rc7Var = new rc7(this, eVar, this.c, j);
        this.N1 = rc7Var;
        rc7Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(on6.M0(2131745362, null));
        vc7 vc7Var = rc7Var.f;
        this.o1 = vc7Var;
        this.n1 = vc7Var;
        this.m1.setAdapter(vc7Var);
        this.m1.y1();
        mca mcaVar = this.m1;
        rc7Var.p = mcaVar;
        mcaVar.setOnItemClickListener(new qo4(rc7Var, (byte) 11));
        sn9 onScrollListener = mcaVar.getOnScrollListener();
        if (onScrollListener == null) {
            mcaVar.setOnScrollListener(rc7Var.D);
        } else {
            mcaVar.setOnScrollListener(new kl1(rc7Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        js4 b = rc7Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, zdf.c(-1.0f, -1));
        rkb a = rc7Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, zdf.c(-1.0f, -1));
        rkb c = rc7Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, zdf.c(-1.0f, -1));
        rc7Var.e();
    }

    @Override
    public final void B0(String str) {
        this.N1.j(str);
    }

    @Override
    public final void D0(int i) {
        super.D0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override
    public final void G0() {
        int i;
        mca mcaVar = this.m1;
        if (mcaVar.getChildCount() <= 0) {
            if (mcaVar.getVisibility() == 0) {
                i = mcaVar.getPaddingTop() - cm.M(8.0f);
            } else {
                i = 0;
            }
            if (this.w1 != i) {
                this.w1 = i;
                D0(i);
                return;
            }
            return;
        }
        super.G0();
    }

    @Override
    public final void dismiss() {
        y12 y12Var = this.U1;
        w12 w12Var = y12Var.i;
        if (w12Var != null && !w12Var.N1.b) {
            y12Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void k0() {
        super.k0();
        int u0 = j6c.u0(j6c.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            n0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        bd7 bd7Var = this.N1.s;
        if (bd7Var != null) {
            bd7Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        rc7 rc7Var = this.N1;
        if (rc7Var.b && this.w1 == 0) {
            this.w1 = cm.M(8.0f);
        }
        super.show();
        rc7Var.b = false;
    }

    @Override
    public final void y0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        rc7 rc7Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            rc7Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = cm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof zw1) {
                boolean ia = ((zw1) eVar).ia();
                this.S1 = true;
                ps6 ps6Var = new ps6(this, n7Var, (byte) 28);
                if (ia) {
                    j = 200;
                } else {
                    j = 0;
                }
                cm.g3(ps6Var, j);
            } else {
                this.S1 = true;
                q0(true);
                n7Var.requestFocus();
                cm.f3(new s46(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        rc7Var.i(true);
    }
}
