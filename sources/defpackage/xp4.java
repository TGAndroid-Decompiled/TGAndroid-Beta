package defpackage;

import android.view.View;
import android.view.ViewConfiguration;
public abstract class xp4 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float a;
    public final int b;
    public final int c;
    public final View d;
    public wp4 e;
    public wp4 f;
    public boolean h;
    public int n;
    public final int[] r = new int[2];

    public xp4(View view) {
        this.d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.b = tapTimeout;
        this.c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        wp4 wp4Var = this.f;
        View view = this.d;
        if (wp4Var != null) {
            view.removeCallbacks(wp4Var);
        }
        wp4 wp4Var2 = this.e;
        if (wp4Var2 != null) {
            view.removeCallbacks(wp4Var2);
        }
    }

    public abstract hoa b();

    public abstract boolean c();

    public boolean d() {
        hoa b = b();
        if (b != null && b.a()) {
            b.dismiss();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp4.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.h = false;
        this.n = -1;
        wp4 wp4Var = this.e;
        if (wp4Var != null) {
            this.d.removeCallbacks(wp4Var);
        }
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }
}
