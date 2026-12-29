package defpackage;

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;
public final class z31 extends v31 implements ax7 {
    public final w31 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public o41 n;

    public z31(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(euh.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(euh.h(56.0f, 48.0f, 8388659));
        w31 w31Var = new w31(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = w31Var;
        w31Var.setPadding(nm.M(4.0f), nm.M(24.0f), nm.M(4.0f), nm.M(0.0f));
        this.d.setDelegate(new y31(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-nm.M(80.0f));
        this.d.setHint(fj6.M0(2131745404, null));
        addView(this.d, euh.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.q3) {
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
        ex7.f(t9f.w0).b(this, ex7.q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(t9f.w0).n(this, ex7.q3);
    }

    public void setBulletin(o41 o41Var) {
        this.n = o41Var;
    }
}
