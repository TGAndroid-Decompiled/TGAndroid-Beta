package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class y89 {
    public final ImageReceiver a;
    public dm b;
    public ea9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = xgc.t0;
    public float h = 1.0f;

    public y89(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        dm dmVar = this.b;
        Rect rect = this.c;
        if (dmVar != null) {
            ul ulVar = dmVar.k;
            if (ulVar != null) {
                ulVar.q0((int) (rect.width() * 0.1f));
            }
            this.b.setColorFilter(this.k);
            this.b.setBounds(rect);
            this.b.setAlpha((int) (this.h * 255.0f));
            this.b.draw(canvas);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(rect.left, rect.top, rect.width(), rect.height());
        imageReceiver.setAlpha(this.h);
        imageReceiver.h(canvas, null);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.I();
            dm dmVar = this.b;
            if (dmVar != null) {
                dmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        dm dmVar2 = this.b;
        if (dmVar2 != null) {
            dmVar2.o(this.f);
        }
    }

    public final void c(Rect rect) {
        this.c.set(rect);
    }

    public final void d(int i) {
        if (this.j != i) {
            this.j = i;
            this.k = new PorterDuffColorFilter(this.j, PorterDuff.Mode.SRC_ATOP);
            View view = this.f;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public final void e(ea9 ea9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, ea9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            dm dmVar = this.b;
            if (dmVar != null) {
                dmVar.o(this.f);
                this.b = null;
            }
            this.e = ea9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (ea9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(this.d).r.get(ea9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Z(cr5.b(tL_availableReaction.select_animation), str, null, null, mr3.f(tL_availableReaction.select_animation, wtb.m6, 0.2f, null), 0L, "tgs", ea9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            dm dmVar2 = new dm(i, xgc.t0, ea9Var.g);
            this.b = dmVar2;
            if (this.g) {
                dmVar2.b(this.f);
            }
            dm dmVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            dmVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
