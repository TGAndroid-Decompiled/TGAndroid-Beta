package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ypb extends View {
    public final hn8 a;
    public boolean b;
    public final io c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public rn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public ypb(Context context, hn8 hn8Var) {
        super(context);
        this.c = new io(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = hn8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ypb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(pm9 pm9Var) {
        boolean z;
        String str;
        String str2;
        if (pm9Var != null && ((str2 = pm9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (pm9Var != null && (str = pm9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.o(this);
        }
        this.f = null;
        if (pm9Var != null) {
            if (pm9Var.g != 0) {
                rn rnVar2 = new rn(3, hwc.w0, pm9Var.g);
                this.f = rnVar2;
                if (this.s) {
                    rnVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(hwc.w0).r.get(pm9Var.f);
                if (tL_availableReaction != null) {
                    this.d.c0(xz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", hw3.f(tL_availableReaction.static_icon, l8c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
