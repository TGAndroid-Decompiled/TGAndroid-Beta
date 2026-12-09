package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x02 extends nkc {
    public final int J1;
    public final m67 K1;
    public final bo4 L1;
    public final kbb M1;
    public final kbb N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final z02 R1;

    public x02(z02 z02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = z02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = nwb.a7;
        o0(nwb.w0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        m67 m67Var = new m67(this, eVar, this.c, j);
        this.K1 = m67Var;
        m67Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(kh6.M0(2131745422, null));
        q67 q67Var = m67Var.f;
        this.l1 = q67Var;
        this.k1 = q67Var;
        this.j1.setAdapter(q67Var);
        this.j1.y1();
        t3a t3aVar = this.j1;
        m67Var.p = t3aVar;
        t3aVar.setOnItemClickListener(new lk4(m67Var, (byte) 11));
        yf9 onScrollListener = t3aVar.getOnScrollListener();
        if (onScrollListener == null) {
            t3aVar.setOnScrollListener(m67Var.D);
        } else {
            t3aVar.setOnScrollListener(new ok1(m67Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        bo4 b = m67Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, k1f.c(-1.0f, -1));
        kbb a = m67Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, k1f.c(-1.0f, -1));
        kbb c = m67Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, k1f.c(-1.0f, -1));
        m67Var.e();
    }

    @Override
    public final void B0(String str) {
        this.K1.j(str);
    }

    @Override
    public final void D0(int i) {
        super.D0(i);
        this.L1.setTranslationY(this.i1.getMeasuredHeight() + i);
        float f = i;
        this.M1.setTranslationY(f);
        this.N1.setTranslationY(f);
    }

    @Override
    public final void G0() {
        int i;
        t3a t3aVar = this.j1;
        if (t3aVar.getChildCount() <= 0) {
            if (t3aVar.getVisibility() == 0) {
                i = t3aVar.getPaddingTop() - bm.M(8.0f);
            } else {
                i = 0;
            }
            if (this.t1 != i) {
                this.t1 = i;
                D0(i);
                return;
            }
            return;
        }
        super.G0();
    }

    @Override
    public final void dismiss() {
        z02 z02Var = this.R1;
        x02 x02Var = z02Var.i;
        if (x02Var != null && !x02Var.K1.b) {
            z02Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int w0 = nwb.w0(nwb.a7, this.H0);
        if (w0 != this.Q1) {
            this.Q1 = w0;
            o0(w0);
        }
    }

    @Override
    public final void onBackPressed() {
        w67 w67Var = this.K1.s;
        if (w67Var != null) {
            w67Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        m67 m67Var = this.K1;
        if (m67Var.b && this.t1 == 0) {
            this.t1 = bm.M(8.0f);
        }
        super.show();
        m67Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        m67 m67Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            m67Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof kw1) {
                boolean ea = ((kw1) eVar).ea();
                this.P1 = true;
                qn6 qn6Var = new qn6(this, n7Var, (byte) 20);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.g3(qn6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                n7Var.requestFocus();
                bm.f3(new qy5(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        m67Var.i(true);
    }
}
