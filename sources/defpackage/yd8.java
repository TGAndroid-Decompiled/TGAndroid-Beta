package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class yd8 extends FrameLayout {
    public ne0 a;
    public FrameLayout b;
    public qh2 c;
    public TextView d;
    public xd8 e;
    public int f;
    public int h;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(ctb.W9, ctb.X9, ctb.V9);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
    }

    public void setImage(sr6 sr6Var) {
        xd8 xd8Var = this.e;
        ne0 ne0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232469);
        String str = sr6Var.c;
        int i = sr6Var.C;
        if (str != null) {
            ne0Var.p(str, null, drawable);
        } else if (sr6Var.I != null) {
            ne0Var.s(sr6Var.J, sr6Var.K, true);
            if (sr6Var.d()) {
                xd8Var.setVisibility(4);
                setContentDescription(ve6.M0(2131753947, null));
                StringBuilder l = mm9.l(i, "thumb://", ":");
                l.append(sr6Var.I);
                ne0Var.p(l.toString(), null, drawable);
            } else if (sr6Var.b) {
                xd8Var.setVisibility(0);
                this.d.setText(gl.h0(sr6Var.E, false, false));
                setContentDescription(ve6.M0(2131753918, null) + ", " + ve6.z(sr6Var.E));
                ne0Var.p("vthumb://" + i + ":" + sr6Var.I, null, drawable);
            } else {
                xd8Var.setVisibility(4);
                setContentDescription(ve6.M0(2131753933, null));
                StringBuilder l2 = mm9.l(i, "thumb://", ":");
                l2.append(sr6Var.I);
                ne0Var.p(l2.toString(), null, drawable);
            }
        } else {
            ne0Var.setImageDrawable(drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(wr6 wr6Var) {
        ne0 ne0Var = this.a;
        Drawable drawable = getResources().getDrawable(2131232469);
        TLRPC.PhotoSize photoSize = wr6Var.M;
        if (photoSize != null) {
            ne0Var.n(jq5.i(photoSize, wr6Var.K), null, drawable, wr6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = wr6Var.L;
        if (photoSize2 != null) {
            ne0Var.n(jq5.i(photoSize2, wr6Var.K), "80_80", drawable, wr6Var);
            return;
        }
        String str = wr6Var.c;
        if (str != null) {
            ne0Var.p(str, null, drawable);
            return;
        }
        String str2 = wr6Var.D;
        if (str2 != null && str2.length() > 0) {
            ne0Var.p(wr6Var.D, null, drawable);
        } else if (a87.W2(wr6Var.J)) {
            ne0Var.n(jq5.c(vd4.x(wr6Var.J.thumbs, 320, false, null, false), wr6Var.J), null, drawable, wr6Var);
        } else {
            ne0Var.setImageDrawable(drawable);
        }
    }
}
