package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class wv1 extends FrameLayout {
    public final vv1 a;
    public final xn5 b;
    public View c;
    public int d;
    public boolean e;

    public wv1(Context context, xn5 xn5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = xn5Var;
        vv1 vv1Var = new vv1(this, bundle);
        this.a = vv1Var;
        vv1Var.ob = true;
    }

    public void a() {
        int i;
        vv1 vv1Var = this.a;
        if (vv1Var.onFragmentCreate()) {
            this.c = vv1Var.fragmentView;
            vv1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = vv1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    vv1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            jr1 jr1Var = vv1Var.A0;
            if (jr1Var != null && (i = this.d) != 0) {
                jr1Var.setPadding(0, i, 0, 0);
            }
            vv1Var.Fa();
            addView(this.c, uxe.c(-1.0f, -1));
            if (this.e) {
                vv1Var.onResume();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setTopPadding(int i) {
        this.d = i;
    }

    public void b(boolean z) {
    }
}
