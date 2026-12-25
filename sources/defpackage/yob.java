package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yob extends View {
    public final hm8 a;
    public boolean b;
    public final io c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public rn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public yob(Context context, hm8 hm8Var) {
        super(context);
        this.c = new io(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = hm8Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yob.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(pl9 pl9Var) {
        boolean z;
        String str;
        String str2;
        if (pl9Var != null && ((str2 = pl9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (pl9Var != null && (str = pl9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.o(this);
        }
        this.f = null;
        if (pl9Var != null) {
            if (pl9Var.g != 0) {
                rn rnVar2 = new rn(3, yuc.w0, pl9Var.g);
                this.f = rnVar2;
                if (this.s) {
                    rnVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(yuc.w0).r.get(pl9Var.f);
                if (tL_availableReaction != null) {
                    this.d.c0(tz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", fw3.f(tL_availableReaction.static_icon, d7c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
