package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class x41 extends FrameLayout {
    public float E;
    public final int a;
    public final rc0 b;
    public final df0 c;
    public final LinearLayout d;
    public final jo e;
    public final jo f;
    public final lk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public x41(zv1 zv1Var, wqb wqbVar, Activity activity) {
        super(activity);
        int i;
        this.a = zv1Var.getCurrentAccount();
        this.r = false;
        df0 df0Var = new df0(activity);
        this.c = df0Var;
        TLRPC.User Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(this.w));
        rc0 rc0Var = new rc0((wqb) null);
        this.b = rc0Var;
        rc0Var.q(Y1);
        df0Var.setRoundRadius(hm.L(16.0f));
        df0Var.g(Y1, rc0Var);
        addView(df0Var, dve.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        jo joVar = new jo(activity, false, false, false);
        this.e = joVar;
        joVar.n = false;
        joVar.getDrawable().r(true, false);
        joVar.setTypeface(hm.o());
        joVar.setTextSize(hm.L(14.0f));
        joVar.setText(nec.r(Y1));
        asb.U(joVar, brb.G6, wqbVar);
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, dve.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        jo joVar2 = new jo(activity, false, false, false);
        this.f = joVar2;
        joVar2.n = false;
        joVar2.getDrawable().r(true, false);
        joVar2.setTextSize(hm.L(13.0f));
        joVar2.setText(nd6.M0(2131753661, null));
        asb.U(joVar2, brb.Xe, wqbVar);
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, dve.o(-1, 17));
        addView(linearLayout, dve.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        lk2 lk2Var = new lk2(activity);
        this.h = lk2Var;
        lk2Var.getDrawable().r(true, true);
        lk2Var.b(0.75f, 350L, r53.h);
        lk2Var.setScaleProperty(0.6f);
        lk2Var.setTypeface(hm.o());
        int L = hm.L(14.0f);
        int i2 = brb.Fi;
        int v0 = brb.v0(i2, wqbVar);
        int v = brb.v(brb.v0(i2, wqbVar), brb.p1(0.12f, -1));
        hg0 i0 = brb.i0(L, L, L, L, v0, v, v);
        wrb M = asb.M(i2);
        lk2Var.setBackground(i0);
        asb.j(lk2Var, i0, M, null, wqbVar);
        lk2Var.setTextSize(hm.L(14.0f));
        lk2Var.setGravity(5);
        asb.U(lk2Var, brb.Ji, wqbVar);
        lk2Var.setPadding(hm.L(13.0f), 0, hm.L(13.0f), 0);
        lk2Var.setOnClickListener(new k1(this, (byte) 26));
        lk2Var.setOnWidthUpdatedListener(new w41(this, (byte) 0));
        if (this.r) {
            i = 2131753662;
        } else {
            i = 2131753659;
        }
        lk2Var.setText(nd6.M0(i, null));
        addView(lk2Var, dve.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232243);
        int i3 = brb.i6;
        hg0 N = brb.N(brb.v0(i3, wqbVar), 0, 0);
        wrb M2 = asb.M(i3);
        imageView.setBackground(N);
        asb.j(imageView, N, null, M2, wqbVar);
        asb.s(imageView, brb.Ue, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, zv1Var, wqbVar, (byte) 11));
        addView(imageView, dve.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(j2));
        rc0 rc0Var = this.b;
        rc0Var.q(Y1);
        this.c.g(Y1, rc0Var);
        this.e.setText(nec.r(Y1));
        if (this.r) {
            i2 = 2131753660;
        } else {
            i2 = 2131753661;
        }
        this.f.setText(nd6.M0(i2, null));
        if (this.r) {
            i3 = 2131753662;
        } else {
            i3 = 2131753659;
        }
        this.h.setText(nd6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        lk2 lk2Var = this.h;
        float c = lk2Var.getDrawable().c() + f + lk2Var.getPaddingLeft() + lk2Var.getPaddingRight() + hm.L(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.E = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}
