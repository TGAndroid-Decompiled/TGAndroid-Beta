package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wb9 {
    public final ImageReceiver a;
    public qm b;
    public bd9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = njc.t0;
    public float h = 1.0f;

    public wb9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        qm qmVar = this.b;
        Rect rect = this.c;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            if (hmVar != null) {
                hmVar.q0((int) (rect.width() * 0.1f));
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
            qm qmVar = this.b;
            if (qmVar != null) {
                qmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        qm qmVar2 = this.b;
        if (qmVar2 != null) {
            qmVar2.o(this.f);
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

    public final void e(bd9 bd9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, bd9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            qm qmVar = this.b;
            if (qmVar != null) {
                qmVar.o(this.f);
                this.b = null;
            }
            this.e = bd9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (bd9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(this.d).r.get(bd9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Z(ws5.b(tL_availableReaction.select_animation), str, null, null, vr3.f(tL_availableReaction.select_animation, nwb.m6, 0.2f, null), 0L, "tgs", bd9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            qm qmVar2 = new qm(i, njc.t0, bd9Var.g);
            this.b = qmVar2;
            if (this.g) {
                qmVar2.b(this.f);
            }
            qm qmVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            qmVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
