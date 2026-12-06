package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zdb extends View {
    public final bd8 a;
    public boolean b;
    public final zm c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public jm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public zdb(Context context, bd8 bd8Var) {
        super(context);
        this.c = new zm(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = bd8Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        jm jmVar = this.f;
        if (jmVar != null) {
            jmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        jm jmVar = this.f;
        if (jmVar != null) {
            jmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zdb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(wb9 wb9Var) {
        boolean z;
        String str;
        String str2;
        if (wb9Var != null && ((str2 = wb9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (wb9Var != null && (str = wb9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        jm jmVar = this.f;
        if (jmVar != null) {
            jmVar.o(this);
        }
        this.f = null;
        if (wb9Var != null) {
            if (wb9Var.g != 0) {
                jm jmVar2 = new jm(3, uic.t0, wb9Var.g);
                this.f = jmVar2;
                if (this.s) {
                    jmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(uic.t0).r.get(wb9Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(sr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", sr3.f(tL_availableReaction.static_icon, svb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
