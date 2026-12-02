package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class zj5 extends FrameLayout implements ptb {
    public final tm E;
    public boolean F;
    public final tm G;
    public long H;
    public int I;
    public gq8 J;
    public Drawable K;
    public final af0 a;
    public final xb b;
    public final oc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final b03 s;
    public final di2 w;
    public final boolean x;
    public boolean y;

    public zj5(stb stbVar, Context context, boolean z) {
        super(context);
        this.c = new oc0((stb) null);
        this.h = ygc.t0;
        j63 j63Var = j63.h;
        this.E = new tm(this, 0L, 350L, j63Var);
        this.G = new tm(this, 0L, 350L, j63Var);
        this.I = xtb.d6;
        this.x = z;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(27.0f));
        addView(af0Var, tye.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        es7.i(xbVar);
        vub.X(xbVar, xtb.G6, stbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, tye.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        b03 b03Var = new b03(context, stbVar);
        this.s = b03Var;
        addView(b03Var, tye.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = xtb.W8;
        int i2 = xtb.U8;
        a03 a03Var = b03Var.a;
        a03Var.v = i;
        a03Var.w = i2;
        b03Var.setGravity(5);
        if (z) {
            di2 di2Var = new di2(21, stbVar, context);
            this.w = di2Var;
            di2Var.b(xtb.B5, xtb.h5, xtb.C5);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(4);
            di2Var.setProgressDelegate(new o35(this, (byte) 10));
            addView(di2Var, tye.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            di2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = uh3.D(j);
        af0 af0Var = this.a;
        int i = this.h;
        oc0 oc0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
            this.e = X1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (X1 != null) {
                xbVar.setText(mhc.k(X1, true));
            } else {
                xbVar.setText("");
            }
            oc0Var.q(this.e);
            af0Var.g(this.e, oc0Var);
        } else {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (M0 != null) {
                xbVar.setText(M0.title);
            } else {
                xbVar.setText("");
            }
            oc0Var.p(M0);
            this.e = null;
            af0Var.g(M0, oc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = zg7.s5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = zg7.s1(i5).X1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) zg7.s1(i5).R.f(this.f);
            b03 b03Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    b03Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            b03Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = zg7.s1(this.h).O2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == uh3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = uh3.j(requirementToContact);
        if (!z) {
            this.E.f(this.F, true);
            if (this.H > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.G.f(z2, true);
        }
        invalidate();
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r20, android.view.View r21, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            af0 af0Var = this.a;
            int measuredWidth = (af0Var.getMeasuredWidth() / 2) + af0Var.getLeft();
            int measuredHeight = (af0Var.getMeasuredHeight() / 2) + af0Var.getTop();
            xtb.n0.setColor(xtb.w0(null, xtb.B5, false));
            xtb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, ol.M(28.0f), xtb.n0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(86.0f), 1073741824));
        this.s.a.D = ol.M(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            b03 b03Var = this.s;
            if (b03Var != null) {
                b03Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
