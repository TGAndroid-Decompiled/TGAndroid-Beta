package defpackage;

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;
public final class y31 extends u31 implements uv7 {
    public final v31 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public n41 n;

    public y31(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(nqh.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(nqh.h(56.0f, 48.0f, 8388659));
        v31 v31Var = new v31(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = v31Var;
        v31Var.setPadding(nm.M(4.0f), nm.M(24.0f), nm.M(4.0f), nm.M(0.0f));
        this.d.setDelegate(new x31(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-nm.M(80.0f));
        this.d.setHint(ki6.M0(2131745437, null));
        addView(this.d, nqh.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.q3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override
    public int getMeasuredBackgroundHeight() {
        return nm.M(30.0f) + this.b.getMeasuredHeight();
    }

    public final void j() {
        if (this.d.getReactionsWindow() != null) {
            this.d.b();
            if (this.d.getReactionsWindow().a != null) {
                this.d.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(b6f.w0).b(this, yv7.q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(b6f.w0).n(this, yv7.q3);
    }

    public void setBulletin(n41 n41Var) {
        this.n = n41Var;
    }
}
