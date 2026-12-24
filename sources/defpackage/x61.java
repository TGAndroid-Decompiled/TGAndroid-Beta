package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class x61 extends FrameLayout {
    public float H;
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final LinearLayout d;
    public final kp e;
    public final kp f;
    public final un2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public x61(yx1 yx1Var, h8c h8cVar, Activity activity) {
        super(activity);
        int i;
        this.a = yx1Var.getCurrentAccount();
        this.r = false;
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        TLRPC.User a2 = yx1Var.getMessagesController().a2(Long.valueOf(this.w));
        le0 le0Var = new le0((h8c) null);
        this.b = le0Var;
        le0Var.q(a2);
        yg0Var.setRoundRadius(cn.M(16.0f));
        yg0Var.g(a2, le0Var);
        addView(yg0Var, mgf.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        kp kpVar = new kp(activity, false, false, false);
        this.e = kpVar;
        kpVar.n = false;
        kpVar.getDrawable().r(true, false);
        kpVar.setTypeface(cn.o());
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setText(uwc.r(a2));
        n9c.U(kpVar, l8c.A6, h8cVar);
        kpVar.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar, mgf.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        kp kpVar2 = new kp(activity, false, false, false);
        this.f = kpVar2;
        kpVar2.n = false;
        kpVar2.getDrawable().r(true, false);
        kpVar2.setTextSize(cn.M(13.0f));
        kpVar2.setText(xo6.M0(2131753654, null));
        n9c.U(kpVar2, l8c.Re, h8cVar);
        kpVar2.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar2, mgf.o(-1, 17));
        addView(linearLayout, mgf.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        un2 un2Var = new un2(activity);
        this.h = un2Var;
        un2Var.getDrawable().r(true, true);
        un2Var.b(0.75f, 350L, m93.h);
        un2Var.setScaleProperty(0.6f);
        un2Var.setTypeface(cn.o());
        int M = cn.M(14.0f);
        int i2 = l8c.xi;
        int u0 = l8c.u0(i2, h8cVar);
        int s = l8c.s(l8c.u0(i2, h8cVar), l8c.q1(0.12f, -1));
        l4a h0 = l8c.h0(M, M, M, M, u0, s, s);
        j9c M2 = n9c.M(i2);
        un2Var.setBackground(h0);
        n9c.j(un2Var, h0, M2, null, h8cVar);
        un2Var.setTextSize(cn.M(14.0f));
        un2Var.setGravity(5);
        n9c.U(un2Var, l8c.Bi, h8cVar);
        un2Var.setPadding(cn.M(13.0f), 0, cn.M(13.0f), 0);
        un2Var.setOnClickListener(new j1(this, (byte) 27));
        un2Var.setOnWidthUpdatedListener(new w61(this, (byte) 0));
        if (this.r) {
            i = 2131753655;
        } else {
            i = 2131753652;
        }
        un2Var.setText(xo6.M0(i, null));
        addView(un2Var, mgf.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232252);
        int i3 = l8c.c6;
        l4a L = l8c.L(l8c.u0(i3, h8cVar), 0, 0);
        j9c M3 = n9c.M(i3);
        imageView.setBackground(L);
        n9c.j(imageView, L, null, M3, h8cVar);
        n9c.s(imageView, l8c.Oe, h8cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, yx1Var, h8cVar, (byte) 11));
        addView(imageView, mgf.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(j2));
        le0 le0Var = this.b;
        le0Var.q(a2);
        this.c.g(a2, le0Var);
        this.e.setText(uwc.r(a2));
        if (this.r) {
            i2 = 2131753653;
        } else {
            i2 = 2131753654;
        }
        this.f.setText(xo6.M0(i2, null));
        if (this.r) {
            i3 = 2131753655;
        } else {
            i3 = 2131753652;
        }
        this.h.setText(xo6.M0(i3, null));
    }

    public final void b() {
        float f = this.H;
        un2 un2Var = this.h;
        float c = un2Var.getDrawable().c() + f + un2Var.getPaddingLeft() + un2Var.getPaddingRight() + cn.M(12.0f);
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
