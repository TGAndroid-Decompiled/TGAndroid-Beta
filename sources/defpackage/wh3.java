package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class wh3 extends sz0 {
    public final vh3 O1;
    public final c81 P1;
    public final vj2 Q1;
    public x71 R1;
    public final x95[] S1;
    public final dj2[] T1;
    public final LinearLayout U1;
    public final u71 V1;
    public final long W1;
    public final m81 X1;

    public wh3(i81 i81Var, c81 c81Var, m81 m81Var, vj2 vj2Var) {
        super((e) i81Var, false, !m81Var.h(), (k0c) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new x95[8];
        this.T1 = new dj2[8];
        this.Q1 = vj2Var;
        this.P1 = c81Var;
        this.X1 = m81Var;
        this.W1 = c81Var.a;
        this.p0 = false;
        S0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = i81Var.getParentActivity();
        F();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        vh3 vh3Var = new vh3(getContext(), c81Var.a, vj2Var);
        this.O1 = vh3Var;
        linearLayout.addView(vh3Var, n6f.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        dj2 dj2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = wi6.M0(2131748432, str2);
                i = p0c.Uj;
            } else if (i3 == r6) {
                M0 = wi6.M0(2131748428, str2);
                i = p0c.Qj;
            } else if (i3 == 2) {
                M0 = wi6.M0(2131748437, str2);
                i = p0c.Rj;
            } else if (i3 == 3) {
                M0 = wi6.M0(2131748434, str2);
                i = p0c.Sj;
            } else if (i3 == 4) {
                M0 = wi6.M0(2131748444, str2);
                i = p0c.Vj;
            } else if (i3 == 5) {
                M0 = wi6.M0(2131748430, str2);
                i = p0c.Wj;
            } else if (i3 == 7) {
                M0 = wi6.M0(2131748429, str2);
                i = p0c.Xj;
            } else {
                M0 = wi6.M0(2131748435, str2);
                i = p0c.Yj;
            }
            String str3 = M0;
            int i4 = i;
            d81 d81Var = (d81) c81Var.d.get(i3);
            if (d81Var != null) {
                j = d81Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            x95[] x95VarArr = this.S1;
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
                x95VarArr[i3] = obj;
                x95 x95Var = this.S1[i3];
                x95Var.d = j;
                x95Var.a = i4;
                dj2 dj2Var2 = new dj2(4, 21, null, parentActivity, false);
                dj2Var2.setTag(Integer.valueOf(i3));
                dj2Var2.setBackgroundDrawable(p0c.L0(false));
                this.U1.addView(dj2Var2, n6f.o(-1, 50));
                dj2Var2.e(str3, bm.j0(j, false, false), true, true, false);
                if (dj2Var2.getTextView() != null) {
                    r1c.X(dj2Var2.getTextView(), p0c.d5, null);
                } else {
                    dj2Var2.setTextColor(p0c.v0(null, p0c.d5, false));
                }
                int i6 = p0c.e7;
                yi2 yi2Var = dj2Var2.r;
                if (yi2Var != null) {
                    yi2Var.b(i4, i4, i6);
                }
                dj2Var2.setOnClickListener(new bh3(this, m81Var, (byte) 1));
                this.T1[i3] = dj2Var2;
                dj2Var = dj2Var2;
                str = null;
            } else {
                str = str2;
                x95VarArr[i3] = str;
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
        vh3 vh3Var2 = this.O1;
        x95[] x95VarArr2 = this.S1;
        vh3Var2.b = x95VarArr2;
        vh3Var2.G = m81Var;
        vh3Var2.invalidate();
        vh3Var2.c = new float[x95VarArr2.length];
        vh3Var2.d = new float[x95VarArr2.length];
        vh3Var2.e = new float[x95VarArr2.length];
        vh3Var2.c(false);
        if (vh3Var2.E > 1) {
            vh3Var2.f = 0.0f;
        } else {
            vh3Var2.f = 1.0f;
        }
        u71 u71Var = new u71(this, getContext(), i81Var);
        this.V1 = u71Var;
        int M = bm.M(80.0f);
        if (u71Var.x == null) {
            u71Var.w = M;
            int i7 = 0;
            while (true) {
                owc owcVar = u71Var.n;
                if (i7 >= owcVar.getViewPages().length) {
                    break;
                }
                bi9 a = u71Var.a(owcVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.V1.setCacheModel(m81Var);
        this.V1.setDelegate(new vj2(this, m81Var, false, (byte) 23));
        mz0 mz0Var = this.p1;
        if (mz0Var != null) {
            mz0Var.setChildLayout(this.V1);
        } else {
            U0();
            this.U1.addView(this.R1, n6f.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        return new sy0(this, (byte) 1);
    }

    @Override
    public final CharSequence F0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override
    public final void L0(oya oyaVar) {
        this.j1.l(new zq2(this, (byte) 5));
        if (this.p1 != null) {
            U0();
            oyaVar.addView(this.R1, n6f.e(-1, 72, 80));
        }
    }

    public final void U0() {
        x71 x71Var = new x71(getContext());
        this.R1 = x71Var;
        x71Var.a.setOnClickListener(new th3(this, (byte) 0));
        vh3 vh3Var = this.O1;
        if (vh3Var != null) {
            this.R1.a(vh3Var.a(), true);
        }
    }
}
