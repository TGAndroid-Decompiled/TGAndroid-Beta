package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class vy3 extends wy3 implements zu7 {
    public final cv b;
    public final ty3 c;
    public final fz3 d;
    public final uy3 e;
    public final sy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final mz3 r;

    public vy3(mz3 mz3Var, Context context) {
        super(context);
        this.r = mz3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 15, context, this);
        this.b = cvVar;
        ty3 ty3Var = new ty3(this);
        this.c = ty3Var;
        cvVar.setAdapter(ty3Var);
        uy3 uy3Var = new uy3(this);
        this.e = uy3Var;
        cvVar.setLayoutManager(uy3Var);
        cvVar.i(new js(this, (byte) 3));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        cvVar.setOnTouchListener(new h8(this, uVar, (byte) 3));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new qq2(this, (byte) 7));
        addView(cvVar, k1f.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = mz3.y1;
        fz3 fz3Var = new fz3(context, mz3Var.H0);
        this.d = fz3Var;
        fz3Var.x = new ka2(this, (byte) 22);
        fz3Var.a(2, false);
        addView(fz3Var, k1f.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        ty3 ty3Var = this.c;
        ty3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            ty3Var.F();
        }
        ty3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            cv cvVar = this.b;
            if (i < cvVar.getChildCount()) {
                Object tag = cvVar.getChildAt(i).getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                    return Math.max(0, childAt.getBottom());
                }
                i++;
            } else {
                return 0.0f;
            }
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.d.setTranslationY(bm.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = mz3.y1;
        dv7.f(this.r.a).b(this, dv7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = mz3.y1;
        dv7.f(this.r.a).n(this, dv7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = mz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}
