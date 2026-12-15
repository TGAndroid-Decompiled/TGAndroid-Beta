package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class yh3 extends wz0 {
    public final xh3 O1;
    public final f81 P1;
    public final r37 Q1;
    public a81 R1;
    public final m95[] S1;
    public final dj2[] T1;
    public final LinearLayout U1;
    public final x71 V1;
    public final long W1;
    public final p81 X1;

    public yh3(l81 l81Var, f81 f81Var, p81 p81Var, r37 r37Var) {
        super((e) l81Var, false, !p81Var.h(), (rxb) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new m95[8];
        this.T1 = new dj2[8];
        this.Q1 = r37Var;
        this.P1 = f81Var;
        this.X1 = p81Var;
        this.W1 = f81Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = l81Var.getParentActivity();
        G();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        xh3 xh3Var = new xh3(getContext(), f81Var.a, r37Var);
        this.O1 = xh3Var;
        linearLayout.addView(xh3Var, x2f.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        dj2 dj2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = fi6.M0(2131748481, str2);
                i = vxb.Uj;
            } else if (i3 == r6) {
                M0 = fi6.M0(2131748477, str2);
                i = vxb.Qj;
            } else if (i3 == 2) {
                M0 = fi6.M0(2131748486, str2);
                i = vxb.Rj;
            } else if (i3 == 3) {
                M0 = fi6.M0(2131748483, str2);
                i = vxb.Sj;
            } else if (i3 == 4) {
                M0 = fi6.M0(2131748493, str2);
                i = vxb.Vj;
            } else if (i3 == 5) {
                M0 = fi6.M0(2131748479, str2);
                i = vxb.Wj;
            } else if (i3 == 7) {
                M0 = fi6.M0(2131748478, str2);
                i = vxb.Xj;
            } else {
                M0 = fi6.M0(2131748484, str2);
                i = vxb.Yj;
            }
            String str3 = M0;
            int i4 = i;
            g81 g81Var = (g81) f81Var.d.get(i3);
            Activity activity = parentActivity;
            if (g81Var != null) {
                j = g81Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            m95[] m95VarArr = this.S1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(bm.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                m95VarArr[i3] = obj;
                m95 m95Var = this.S1[i3];
                m95Var.d = j;
                m95Var.a = i4;
                parentActivity = activity;
                dj2 dj2Var2 = new dj2(parentActivity, 4, 21, false, null);
                dj2Var2.setTag(Integer.valueOf(i3));
                dj2Var2.setBackgroundDrawable(vxb.K0(false));
                this.U1.addView(dj2Var2, x2f.o(-1, 50));
                dj2Var2.e(str3, bm.j0(j, false, false), true, true, false);
                if (dj2Var2.getTextView() != null) {
                    xyb.X(dj2Var2.getTextView(), vxb.d5, null);
                } else {
                    dj2Var2.setTextColor(vxb.v0(null, vxb.d5, false));
                }
                int i6 = vxb.e7;
                yi2 yi2Var = dj2Var2.r;
                if (yi2Var != null) {
                    yi2Var.b(i4, i4, i6);
                }
                dj2Var2.setOnClickListener(new eh3(this, p81Var, (byte) 1));
                this.T1[i3] = dj2Var2;
                dj2Var = dj2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                m95VarArr[i3] = str;
                this.T1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (dj2Var != null) {
            dj2Var.setNeedDivider(false);
        }
        xh3 xh3Var2 = this.O1;
        m95[] m95VarArr2 = this.S1;
        xh3Var2.b = m95VarArr2;
        xh3Var2.G = p81Var;
        xh3Var2.invalidate();
        xh3Var2.c = new float[m95VarArr2.length];
        xh3Var2.d = new float[m95VarArr2.length];
        xh3Var2.e = new float[m95VarArr2.length];
        xh3Var2.c(false);
        if (xh3Var2.E > 1) {
            xh3Var2.f = 0.0f;
        } else {
            xh3Var2.f = 1.0f;
        }
        x71 x71Var = new x71(this, getContext(), l81Var);
        this.V1 = x71Var;
        int M = bm.M(80.0f);
        if (x71Var.x == null) {
            x71Var.w = M;
            int i7 = 0;
            while (true) {
                vsc vscVar = x71Var.n;
                if (i7 >= vscVar.getViewPages().length) {
                    break;
                }
                ag9 a = x71Var.a(vscVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.V1.setCacheModel(p81Var);
        this.V1.setDelegate(new r37(this, p81Var, (byte) 21));
        qz0 qz0Var = this.p1;
        if (qz0Var != null) {
            qz0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, x2f.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        return new wy0(this, (byte) 1);
    }

    @Override
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override
    public final void K0(jwa jwaVar) {
        this.j1.k(new br2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            jwaVar.addView(this.R1, x2f.e(-1, 72, 80));
        }
    }

    public final void T0() {
        a81 a81Var = new a81(getContext());
        this.R1 = a81Var;
        a81Var.a.setOnClickListener(new vh3(this, (byte) 0));
        xh3 xh3Var = this.O1;
        if (xh3Var != null) {
            this.R1.a(xh3Var.a(), true);
        }
    }
}
