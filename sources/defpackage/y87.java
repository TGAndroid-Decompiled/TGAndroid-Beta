package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class y87 extends FrameLayout {
    public final js6 H;
    public final ArrayList I;
    public final u87 J;
    public final en0 K;
    public bnc a;
    public final boolean b;
    public final wu1 c;
    public final d87 d;
    public final w87 e;
    public final tr1 f;
    public ValueAnimator h;
    public final s8d n;
    public final iqb r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public y87(Context context, wu1 wu1Var, en0 en0Var, d87 d87Var, s8d s8dVar, iqb iqbVar, int i, u87 u87Var, int i2, final boolean z) {
        super(context);
        this.H = new js6(this, (byte) 3);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = wu1Var;
        this.x = i;
        this.K = en0Var;
        this.n = s8dVar;
        this.r = iqbVar;
        this.d = d87Var;
        this.J = u87Var;
        this.f = new tr1(this, context, u87Var, (byte) 3);
        w87 w87Var = new w87(context, u87Var);
        this.e = w87Var;
        cn0 c = en0Var.c(w87Var, null, false);
        c.q(u3h.k(u87Var));
        c.V.e = true;
        c.r(pm.M(8.0f));
        c.s(pm.M(16.0f));
        w87Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && d87Var.a != null) {
                this.e.a(0, rf6.M0(2131748153, null));
            } else if (i4 == 1 && d87Var.b != null && !z) {
                this.e.a(1, rf6.M0(2131748157, null));
            } else {
                if (i4 == 2 && d87Var.c != null && !z) {
                    this.e.a(2, rf6.M0(2131748156, null));
                }
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new to0((byte) 3, context, this));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, g2i.e(-1, 66, 87));
        addView(this.f, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new ol3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    y87.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(jb2.V).scaleY(1.0f);
    }

    public final void a(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y87.a(boolean):void");
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(bnc bncVar) {
        this.a = bncVar;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    s87 s87Var = (s87) view;
                    if (s87Var.a == 1) {
                        s87Var.i();
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
