package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wcb extends rbb {
    public final p99 M;
    public final vcb N;
    public final l89 O;
    public final ImageReceiver P;
    public final un Q;
    public final wo R;
    public boolean S;

    public wcb(Context context, tbb tbbVar, bac bacVar, by3 by3Var) {
        super(context, tbbVar, bacVar);
        blb blbVar;
        ArrayList arrayList;
        vcb vcbVar = new vcb(this);
        this.N = vcbVar;
        l89 l89Var = new l89(this);
        this.O = l89Var;
        this.P = new ImageReceiver(this);
        this.Q = new un(this);
        this.R = new wo(false, false, false);
        p99 e = p99.e(bacVar.reaction);
        this.M = e;
        if (bacVar.flipped) {
            vcbVar.b(true, false);
        }
        vcbVar.c(getScaleX());
        l89Var.e(e);
        by3Var.getClass();
        String str = e.f;
        str = str == null ? z77.V(en.e(by3Var.b, e.g)) : str;
        if (str != null && (arrayList = (ArrayList) by3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                by3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.M.f != null && (blbVar = (blb) cw6.e0(zhf.w0).r.get(this.M.f)) != null) {
            this.P.b0(tq5.c(blbVar.center_icon), "40_40_lastreactframe", null, "webp", blbVar, 1);
        }
        wo woVar = this.R;
        woVar.b = 17;
        woVar.x(pm.r1("fonts/rcondensedbold.ttf"));
        this.R.w(pm.M(18.0f));
        this.R.N = pm.q.x;
        if (bacVar.dark) {
            this.N.a();
            this.R.u(-1);
        }
    }

    @Override
    public final void a(Canvas canvas) {
        float f;
        int i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        vcb vcbVar = this.N;
        vcbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        vcbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = vcbVar.getBounds().centerX() - measuredWidth2;
        float centerY = vcbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = vcbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = vcbVar.getBounds().centerY() + measuredWidth2;
        float height = (vcbVar.getBounds().height() * 0.427f) + vcbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.S) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = this.Q.f(false, f);
        Rect rect = pm.Q;
        rect.set((int) centerX, (int) pm.V1(centerY, f2, f4), (int) centerX2, (int) pm.V1(centerY2, f3, f4));
        if (vcbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        l89 l89Var = this.O;
        l89Var.d(i);
        l89Var.c(rect);
        l89Var.a(canvas);
        float height2 = (vcbVar.getBounds().height() * 0.839f) + vcbVar.getBounds().top;
        wo woVar = this.R;
        woVar.setBounds(vcbVar.getBounds().left, (int) (height2 - pm.M(10.0f)), vcbVar.getBounds().right, (int) (pm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f4, f4, vcbVar.getBounds().centerX(), height2);
        woVar.draw(canvas);
        canvas.restore();
    }

    public final void c(x0d x0dVar, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        un unVar = this.Q;
        if (x0dVar != null) {
            for (int i = 0; i < x0dVar.reactions.size(); i++) {
                if (s99.c(x0dVar.reactions.get(i).reaction, this.M)) {
                    if (z && this.S) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (x0dVar.reactions.get(i).count > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.S = z3;
                    this.R.t(pm.p0(x0dVar.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.S) {
                            f = 1.0f;
                        }
                        unVar.f(true, f);
                        return;
                    }
                    return;
                }
            }
        }
        this.S = false;
        invalidate();
        if (!z) {
            if (this.S) {
                f = 1.0f;
            }
            unVar.f(true, f);
        }
    }

    public en getAnimatedEmojiDrawable() {
        return this.O.b;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.b(true);
        this.P.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.b(false);
        this.P.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.R.w(Math.min(pm.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.N.c(f);
            super.setScaleX(f);
        }
    }
}
