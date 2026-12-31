package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class x8b extends View {
    public final vb8 a;
    public boolean b;
    public final un c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public en f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public x8b(Context context, vb8 vb8Var) {
        super(context);
        this.c = new un(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = vb8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        en enVar = this.f;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        en enVar = this.f;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8b.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(p99 p99Var) {
        boolean z;
        String str;
        String str2;
        if (p99Var != null && ((str2 = p99Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (p99Var != null && (str = p99Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        en enVar = this.f;
        if (enVar != null) {
            enVar.o(this);
        }
        this.f = null;
        if (p99Var != null) {
            if (p99Var.g != 0) {
                en enVar2 = new en(3, zhf.w0, p99Var.g);
                this.f = enVar2;
                if (this.s) {
                    enVar2.b(this);
                }
            } else {
                blb blbVar = (blb) cw6.e0(zhf.w0).r.get(p99Var.f);
                if (blbVar != null) {
                    this.d.b0(tq5.c(blbVar.center_icon), "40_40_lastreactframe", lr3.f(blbVar.static_icon, ave.U6, 1.0f, null), "webp", blbVar, 1);
                }
            }
        }
        invalidate();
    }
}
