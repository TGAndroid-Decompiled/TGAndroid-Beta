package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class xg3 extends sz0 {
    public final wg3 R1;
    public final a81 S1;
    public final e17 T1;
    public v71 U1;
    public final k85[] V1;
    public final bh2[] W1;
    public final LinearLayout X1;
    public final s71 Y1;
    public final long Z1;
    public final l81 a2;

    public xg3(h81 h81Var, a81 a81Var, l81 l81Var, e17 e17Var) {
        super((e) h81Var, false, !l81Var.h(), (wue) null);
        String M0;
        int i;
        long j;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new k85[8];
        this.W1 = new bh2[8];
        this.T1 = e17Var;
        this.S1 = a81Var;
        this.a2 = l81Var;
        this.Z1 = a81Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = h81Var.getParentActivity();
        D();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        wg3 wg3Var = new wg3(getContext(), a81Var.a, e17Var);
        this.R1 = wg3Var;
        linearLayout.addView(wg3Var, g2i.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        bh2 bh2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = rf6.M0(2131748399, str2);
                i = ave.Uj;
            } else if (i3 == r6) {
                M0 = rf6.M0(2131748365, str2);
                i = ave.Qj;
            } else if (i3 == 2) {
                M0 = rf6.M0(2131748404, str2);
                i = ave.Rj;
            } else if (i3 == 3) {
                M0 = rf6.M0(2131748401, str2);
                i = ave.Sj;
            } else if (i3 == 4) {
                M0 = rf6.M0(2131748411, str2);
                i = ave.Vj;
            } else if (i3 == 5) {
                M0 = rf6.M0(2131748397, str2);
                i = ave.Wj;
            } else if (i3 == 7) {
                M0 = rf6.M0(2131748396, str2);
                i = ave.Xj;
            } else {
                M0 = rf6.M0(2131748402, str2);
                i = ave.Yj;
            }
            String str3 = M0;
            int i4 = i;
            b81 b81Var = (b81) a81Var.d.get(i3);
            if (b81Var != null) {
                j = b81Var.a;
            } else {
                j = 0;
            }
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            k85[] k85VarArr = this.V1;
            if (i5 > 0) {
                ?? obj = new Object();
                Paint paint = new Paint((int) r6);
                obj.e = paint;
                obj.b = r6;
                obj.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(pm.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                k85VarArr[i3] = obj;
                k85 k85Var = this.V1[i3];
                k85Var.d = j;
                k85Var.a = i4;
                bh2 bh2Var2 = new bh2(4, 21, null, parentActivity, false);
                bh2Var2.setTag(Integer.valueOf(i3));
                bh2Var2.setBackgroundDrawable(ave.L0(false));
                this.X1.addView(bh2Var2, g2i.o(-1, 50));
                bh2Var2.e(str3, pm.j0(j, false, false), true, true, false);
                if (bh2Var2.getTextView() != null) {
                    bwe.X(bh2Var2.getTextView(), ave.d5, null);
                } else {
                    bh2Var2.setTextColor(ave.v0(null, ave.d5, false));
                }
                int i6 = ave.e7;
                xg2 xg2Var = bh2Var2.r;
                if (xg2Var != null) {
                    xg2Var.b(i4, i4, i6);
                }
                bh2Var2.setOnClickListener(new ug3(this, l81Var, (byte) 0));
                this.W1[i3] = bh2Var2;
                bh2Var = bh2Var2;
                str = null;
            } else {
                str = str2;
                k85VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (bh2Var != null) {
            bh2Var.setNeedDivider(false);
        }
        wg3 wg3Var2 = this.R1;
        k85[] k85VarArr2 = this.V1;
        wg3Var2.b = k85VarArr2;
        wg3Var2.J = l81Var;
        wg3Var2.invalidate();
        wg3Var2.c = new float[k85VarArr2.length];
        wg3Var2.d = new float[k85VarArr2.length];
        wg3Var2.e = new float[k85VarArr2.length];
        wg3Var2.c(false);
        if (wg3Var2.H > 1) {
            wg3Var2.f = 0.0f;
        } else {
            wg3Var2.f = 1.0f;
        }
        s71 s71Var = new s71(this, getContext(), h81Var);
        this.Y1 = s71Var;
        int M = pm.M(80.0f);
        if (s71Var.x == null) {
            s71Var.w = M;
            int i7 = 0;
            while (true) {
                urf urfVar = s71Var.n;
                if (i7 >= urfVar.getViewPages().length) {
                    break;
                }
                rb9 a = s71Var.a(urfVar.getViewPages()[i7]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i7++;
            }
        }
        this.Y1.setCacheModel(l81Var);
        this.Y1.setDelegate(new uh2(this, l81Var, (byte) 28));
        nz0 nz0Var = this.s1;
        if (nz0Var != null) {
            nz0Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, g2i.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        return new xc(this, (byte) 5);
    }

    @Override
    public final CharSequence E0() {
        return this.q1.getMessagesController().e1(this.Z1);
    }

    @Override
    public final void L0(cqa cqaVar) {
        this.m1.l(new qo2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            cqaVar.addView(this.U1, g2i.e(-1, 72, 80));
        }
    }

    public final void U0() {
        v71 v71Var = new v71(getContext());
        this.U1 = v71Var;
        v71Var.a.setOnClickListener(new dg3(this, (byte) 1));
        wg3 wg3Var = this.R1;
        if (wg3Var != null) {
            this.U1.a(wg3Var.a(), true);
        }
    }
}
