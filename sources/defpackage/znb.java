package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class znb extends View {
    public final vl8 a;
    public boolean b;
    public final hn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public rm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public znb(Context context, vl8 vl8Var) {
        super(context);
        this.c = new hn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = vl8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        rm rmVar = this.f;
        if (rmVar != null) {
            rmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        rm rmVar = this.f;
        if (rmVar != null) {
            rmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.znb.onDraw(android.graphics.Canvas):void");
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(vk9 vk9Var) {
        boolean z;
        String str;
        String str2;
        if (vk9Var != null && ((str2 = vk9Var.f) == null || !str2.equals("❤"))) {
            z = false;
        } else {
            z = true;
        }
        this.n = z;
        if (vk9Var != null && (str = vk9Var.f) != null && str.equals("❤")) {
            this.b = true;
        } else {
            this.b = false;
        }
        rm rmVar = this.f;
        if (rmVar != null) {
            rmVar.o(this);
        }
        this.f = null;
        if (vk9Var != null) {
            if (vk9Var.g != 0) {
                rm rmVar2 = new rm(3, ztc.w0, vk9Var.g);
                this.f = rmVar2;
                if (this.s) {
                    rmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(ztc.w0).r.get(vk9Var.f);
                if (tL_availableReaction != null) {
                    this.d.c0(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", av3.f(tL_availableReaction.static_icon, j6c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
