package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class wb7 extends FrameLayout {
    public final bv6 H;
    public final ArrayList I;
    public final sb7 J;
    public final kn0 K;
    public cic a;
    public final boolean b;
    public final yv1 c;
    public final bb7 d;
    public final ub7 e;
    public final ms1 f;
    public ValueAnimator h;
    public final qzc n;
    public final tub r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public wb7(Context context, yv1 yv1Var, kn0 kn0Var, bb7 bb7Var, qzc qzcVar, tub tubVar, int i, sb7 sb7Var, int i2, final boolean z) {
        super(context);
        this.H = new bv6(this, (byte) 3);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = yv1Var;
        this.x = i;
        this.K = kn0Var;
        this.n = qzcVar;
        this.r = tubVar;
        this.d = bb7Var;
        this.J = sb7Var;
        this.f = new ms1(this, context, sb7Var, (byte) 3);
        ub7 ub7Var = new ub7(context, sb7Var);
        this.e = ub7Var;
        in0 c = kn0Var.c(ub7Var, null, false);
        c.q(ksg.k(sb7Var));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ub7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && bb7Var.a != null) {
                this.e.a(0, ki6.M0(2131748186, null));
            } else if (i4 == 1 && bb7Var.b != null && !z) {
                this.e.a(1, ki6.M0(2131748190, null));
            } else {
                if (i4 == 2 && bb7Var.c != null && !z) {
                    this.e.a(2, ki6.M0(2131748189, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ap0((byte) 3, context, this));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, nqh.e(-1, 66, 87));
        addView(this.f, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new en3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    wb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(qc2.V).scaleY(1.0f);
    }

    public final void a(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb7.a(boolean):void");
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(cic cicVar) {
        this.a = cicVar;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    qb7 qb7Var = (qb7) view;
                    if (qb7Var.a == 1) {
                        qb7Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
