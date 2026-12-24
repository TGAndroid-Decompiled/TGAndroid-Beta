package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class wj8 extends FrameLayout {
    public mf0 a;
    public FrameLayout b;
    public yi2 c;
    public TextView d;
    public vj8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(p0c.Q9, p0c.R9, p0c.P9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(xv6 xv6Var) {
        vj8 vj8Var = this.e;
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232480);
        String str = xv6Var.c;
        int i = xv6Var.C;
        if (str != null) {
            mf0Var.p(str, null, drawable);
        } else if (xv6Var.I != null) {
            mf0Var.s(xv6Var.J, xv6Var.K, true);
            if (xv6Var.d()) {
                vj8Var.setVisibility(4);
                setContentDescription(wi6.M0(2131753947, null));
                StringBuilder m = nu9.m(i, "thumb://", ":");
                m.append(xv6Var.I);
                mf0Var.p(m.toString(), null, drawable);
            } else if (xv6Var.b) {
                vj8Var.setVisibility(0);
                this.d.setText(bm.h0(xv6Var.E, false, false));
                setContentDescription(wi6.M0(2131753918, null) + ", " + wi6.z(xv6Var.E));
                mf0Var.p("vthumb://" + i + ":" + xv6Var.I, null, drawable);
            } else {
                vj8Var.setVisibility(4);
                setContentDescription(wi6.M0(2131753933, null));
                StringBuilder m2 = nu9.m(i, "thumb://", ":");
                m2.append(xv6Var.I);
                mf0Var.p(m2.toString(), null, drawable);
            }
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(bw6 bw6Var) {
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232480);
        TLRPC.PhotoSize photoSize = bw6Var.M;
        if (photoSize != null) {
            mf0Var.n(gu5.i(photoSize, bw6Var.K), null, drawable, bw6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = bw6Var.L;
        if (photoSize2 != null) {
            mf0Var.n(gu5.i(photoSize2, bw6Var.K), "80_80", drawable, bw6Var);
            return;
        }
        String str = bw6Var.c;
        if (str != null) {
            mf0Var.p(str, null, drawable);
            return;
        }
        String str2 = bw6Var.D;
        if (str2 != null && str2.length() > 0) {
            mf0Var.p(bw6Var.D, null, drawable);
        } else if (fc7.g3(bw6Var.J)) {
            mf0Var.n(gu5.c(uf4.y(bw6Var.J.thumbs, 320, false, null, false), bw6Var.J), null, drawable, bw6Var);
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }
}
