package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zz1 extends View {
    public cd9 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final cd9 d;
    public boolean e;
    public boolean f;
    public long h;
    public boolean n;
    public long r;
    public float s;
    public float w;
    public float x;
    public float y;

    public zz1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.K = chatActivityEnterView;
        this.h = -1L;
        this.F = new float[3];
        this.H = -1L;
        this.I = new Paint(1);
        cd9 cd9Var = new cd9(2131623975, bm.M(28.0f), bm.M(28.0f), false, null);
        this.d = cd9Var;
        cd9Var.n0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos((((float) (j % 1300)) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        cd9 cd9Var = this.d;
        cd9Var.P(true, 0.0f);
        if (this.b) {
            cd9Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.J0(p0c.Uf));
        this.a = 1.0f;
        System.currentTimeMillis();
        this.H = -1L;
        this.h = -1L;
        this.c = false;
        this.d.stop();
        this.n = false;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        invalidate();
    }

    public final void d(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        if (z) {
            g();
        }
        invalidate();
    }

    public final float e() {
        float i = (1.0f - Utilities.i(this.x / 0.8f, 1.0f, 0.0f)) * this.w;
        return m0c.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = p0c.Uf;
        int i2 = ChatActivityEnterView.V7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int J0 = chatActivityEnterView.J0(i);
        int J02 = chatActivityEnterView.J0(p0c.De);
        int J03 = chatActivityEnterView.J0(p0c.Pf);
        chatActivityEnterView.l4.setColor(J0);
        cd9 cd9Var = this.d;
        cd9Var.a0 = true;
        cd9Var.M(J03, "Cup Red");
        cd9Var.M(J03, "Box Red");
        cd9Var.M(J03, "Cup Grey");
        cd9Var.M(J03, "Box Grey");
        cd9Var.M(J03, "Box_Grey 2");
        cd9Var.M(J03, "Line 1");
        cd9Var.M(J03, "Line 2");
        cd9Var.M(J03, "Line 3");
        cd9Var.M(J02, "Line 1 Dup");
        cd9Var.M(J02, "Line 2 Dup");
        cd9Var.M(J02, "Line 3 Dup");
        cd9Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        cd9Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final cd9 g() {
        if (this.E == null) {
            cd9 cd9Var = new cd9(2131623977, bm.M(28.0f), bm.M(28.0f), false, null);
            this.E = cd9Var;
            cd9Var.F(true);
            this.E.n0 = false;
            int i = p0c.Pf;
            int i2 = ChatActivityEnterView.V7;
            int J0 = this.K.J0(i);
            cd9 cd9Var2 = this.E;
            cd9Var2.a0 = true;
            cd9Var2.M(J0, "Cup Grey");
            this.E.M(J0, "Box_Grey 2");
            this.E.M(J0, "Box Grey");
            this.E.j();
            this.E.N(this);
            this.E.P(true, 0.0f);
        }
        return this.E;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        boolean z = this.c;
        cd9 cd9Var = this.d;
        if (z) {
            cd9Var.start();
        }
        cd9Var.N(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        cd9 cd9Var = this.d;
        cd9Var.stop();
        cd9Var.N(null);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }
}
