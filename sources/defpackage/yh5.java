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
public final class yh5 extends FrameLayout implements tqb {
    public final mn E;
    public boolean F;
    public final mn G;
    public long H;
    public int I;
    public mn8 J;
    public Drawable K;
    public final df0 a;
    public final xb b;
    public final rc0 c;
    public int d;
    public TLRPC.User e;
    public long f;
    public final int h;
    public float n;
    public boolean r;
    public final kz2 s;
    public final vh2 w;
    public final boolean x;
    public boolean y;

    public yh5(wqb wqbVar, Context context, boolean z) {
        super(context);
        this.c = new rc0((wqb) null);
        this.h = aec.t0;
        r53 r53Var = r53.h;
        this.E = new mn(this, 0L, 350L, r53Var);
        this.G = new mn(this, 0L, 350L, r53Var);
        this.I = brb.d6;
        this.x = z;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(27.0f));
        addView(df0Var, dve.d(54, 54.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        xb xbVar = new xb(context, (byte) 21);
        this.b = xbVar;
        op7.i(xbVar);
        asb.X(xbVar, brb.G6, wqbVar);
        xbVar.setTextSize(1, 12.0f);
        xbVar.setMaxLines(1);
        xbVar.setGravity(49);
        xbVar.setLines(1);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(xbVar, dve.d(-1, -2.0f, 51, 6.0f, 64.0f, 6.0f, 0.0f));
        kz2 kz2Var = new kz2(context, wqbVar);
        this.s = kz2Var;
        addView(kz2Var, dve.d(-1, 28.0f, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        int i = brb.W8;
        int i2 = brb.U8;
        jz2 jz2Var = kz2Var.a;
        jz2Var.v = i;
        jz2Var.w = i2;
        kz2Var.setGravity(5);
        if (z) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.w = vh2Var;
            vh2Var.b(brb.B5, brb.h5, brb.C5);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(4);
            vh2Var.setProgressDelegate(new ux4(this, (byte) 13));
            addView(vh2Var, dve.d(24, 24.0f, 49, 19.0f, 42.0f, 0.0f, 0.0f));
            vh2Var.a(false, false);
            setWillNotDraw(false);
        }
    }

    public final void a(long j, boolean z, CharSequence charSequence) {
        if (this.f != j) {
            this.r = false;
            invalidate();
        }
        this.f = j;
        boolean D = fh3.D(j);
        df0 df0Var = this.a;
        int i = this.h;
        rc0 rc0Var = this.c;
        xb xbVar = this.b;
        if (D) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            this.e = Y1;
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (Y1 != null) {
                xbVar.setText(nec.k(Y1, true));
            } else {
                xbVar.setText("");
            }
            rc0Var.q(this.e);
            df0Var.g(this.e, rc0Var);
        } else {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            if (charSequence != null) {
                xbVar.setText(charSequence);
            } else if (N0 != null) {
                xbVar.setText(N0.title);
            } else {
                xbVar.setText("");
            }
            rc0Var.p(N0);
            this.e = null;
            df0Var.g(N0, rc0Var);
        }
        c(false);
        b(0);
    }

    public final void b(int i) {
        int i2;
        int i3 = ye7.t5;
        int i4 = i & 4;
        int i5 = this.h;
        if (i4 != 0 && this.e != null) {
            this.e = ye7.t1(i5).Y1(Long.valueOf(this.e.id));
            this.a.invalidate();
            invalidate();
        }
        if (i == 0 || (i & 256) != 0 || (i & 2048) != 0) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ye7.t1(i5).R.f(this.f);
            kz2 kz2Var = this.s;
            if (dialog != null && (i2 = dialog.unread_count) != 0) {
                if (this.d != i2) {
                    this.d = i2;
                    kz2Var.a.c(i2, this.r);
                    return;
                }
                return;
            }
            this.d = 0;
            kz2Var.a.c(0, this.r);
        }
    }

    public final void c(boolean z) {
        TL_account.RequirementToContact requirementToContact;
        boolean z2;
        if (this.y && this.e != null) {
            requirementToContact = ye7.t1(this.h).Q2(this.e.id);
        } else {
            requirementToContact = null;
        }
        boolean z3 = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.F == z3 && this.H == fh3.j(requirementToContact)) {
            return;
        }
        this.F = z3;
        this.H = fh3.j(requirementToContact);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh5.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getDialogId() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            df0 df0Var = this.a;
            int measuredWidth = (df0Var.getMeasuredWidth() / 2) + df0Var.getLeft();
            int measuredHeight = (df0Var.getMeasuredHeight() / 2) + df0Var.getTop();
            brb.n0.setColor(brb.w0(null, brb.B5, false));
            brb.n0.setAlpha((int) (this.w.getProgress() * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, hm.L(28.0f), brb.n0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(86.0f), 1073741824));
        this.s.a.D = hm.L(13.0f);
    }

    @Override
    public final void updateColors() {
        try {
            kz2 kz2Var = this.s;
            if (kz2Var != null) {
                kz2Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
