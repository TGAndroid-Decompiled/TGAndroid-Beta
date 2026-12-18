package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class x51 extends FrameLayout {
    public float H;
    public final int a;
    public final ld0 b;
    public final xf0 c;
    public final LinearLayout d;
    public final ko e;
    public final ko f;
    public final rm2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public x51(zw1 zw1Var, f6c f6cVar, Activity activity) {
        super(activity);
        int i;
        this.a = zw1Var.getCurrentAccount();
        this.r = false;
        xf0 xf0Var = new xf0(activity);
        this.c = xf0Var;
        TLRPC.User X1 = zw1Var.getMessagesController().X1(Long.valueOf(this.w));
        ld0 ld0Var = new ld0((f6c) null);
        this.b = ld0Var;
        ld0Var.q(X1);
        xf0Var.setRoundRadius(cm.M(16.0f));
        xf0Var.g(X1, ld0Var);
        addView(xf0Var, zdf.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        ko koVar = new ko(activity, false, false, false);
        this.e = koVar;
        koVar.n = false;
        koVar.getDrawable().r(true, false);
        koVar.setTypeface(cm.o());
        koVar.setTextSize(cm.M(14.0f));
        koVar.setText(muc.r(X1));
        m7c.U(koVar, j6c.A6, f6cVar);
        koVar.setEllipsizeByGradient(true);
        linearLayout.addView(koVar, zdf.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        ko koVar2 = new ko(activity, false, false, false);
        this.f = koVar2;
        koVar2.n = false;
        koVar2.getDrawable().r(true, false);
        koVar2.setTextSize(cm.M(13.0f));
        koVar2.setText(on6.M0(2131753686, null));
        m7c.U(koVar2, j6c.Re, f6cVar);
        koVar2.setEllipsizeByGradient(true);
        linearLayout.addView(koVar2, zdf.o(-1, 17));
        addView(linearLayout, zdf.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        rm2 rm2Var = new rm2(activity);
        this.h = rm2Var;
        rm2Var.getDrawable().r(true, true);
        rm2Var.b(0.75f, 350L, i83.h);
        rm2Var.setScaleProperty(0.6f);
        rm2Var.setTypeface(cm.o());
        int M = cm.M(14.0f);
        int i2 = j6c.xi;
        int u0 = j6c.u0(i2, f6cVar);
        int s = j6c.s(j6c.u0(i2, f6cVar), j6c.p1(0.12f, -1));
        w2a g0 = j6c.g0(M, M, M, M, u0, s, s);
        i7c M2 = m7c.M(i2);
        rm2Var.setBackground(g0);
        m7c.j(rm2Var, g0, M2, null, f6cVar);
        rm2Var.setTextSize(cm.M(14.0f));
        rm2Var.setGravity(5);
        m7c.U(rm2Var, j6c.Bi, f6cVar);
        rm2Var.setPadding(cm.M(13.0f), 0, cm.M(13.0f), 0);
        rm2Var.setOnClickListener(new j1(this, (byte) 26));
        rm2Var.setOnWidthUpdatedListener(new w51(this, (byte) 0));
        if (this.r) {
            i = 2131753687;
        } else {
            i = 2131753684;
        }
        rm2Var.setText(on6.M0(i, null));
        addView(rm2Var, zdf.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232251);
        int i3 = j6c.c6;
        w2a K = j6c.K(j6c.u0(i3, f6cVar), 0, 0);
        i7c M3 = m7c.M(i3);
        imageView.setBackground(K);
        m7c.j(imageView, K, null, M3, f6cVar);
        m7c.s(imageView, j6c.Oe, f6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, zw1Var, f6cVar, (byte) 11));
        addView(imageView, zdf.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
    }

    public final void a(int i, long j, long j2, String str) {
        int i2;
        int i3;
        this.s = j;
        this.w = j2;
        this.y = str;
        this.x = i;
        boolean z = true;
        if ((i & 1) == 0) {
            z = false;
        }
        this.r = z;
        TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(j2));
        ld0 ld0Var = this.b;
        ld0Var.q(X1);
        this.c.g(X1, ld0Var);
        this.e.setText(muc.r(X1));
        if (this.r) {
            i2 = 2131753685;
        } else {
            i2 = 2131753686;
        }
        this.f.setText(on6.M0(i2, null));
        if (this.r) {
            i3 = 2131753687;
        } else {
            i3 = 2131753684;
        }
        this.h.setText(on6.M0(i3, null));
    }

    public final void b() {
        float f = this.H;
        rm2 rm2Var = this.h;
        float c = rm2Var.getDrawable().c() + f + rm2Var.getPaddingLeft() + rm2Var.getPaddingRight() + cm.M(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.H = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}
