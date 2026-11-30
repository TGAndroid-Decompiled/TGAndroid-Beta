package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class y31 extends FrameLayout {
    public float E;
    public final int a;
    public final rb0 b;
    public final de0 c;
    public final LinearLayout d;
    public final hn e;
    public final hn f;
    public final mj2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public y31(cv1 cv1Var, kqb kqbVar, Activity activity) {
        super(activity);
        int i;
        this.a = cv1Var.getCurrentAccount();
        this.r = false;
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        TLRPC.User X1 = cv1Var.getMessagesController().X1(Long.valueOf(this.w));
        rb0 rb0Var = new rb0((kqb) null);
        this.b = rb0Var;
        rb0Var.q(X1);
        de0Var.setRoundRadius(gl.M(16.0f));
        de0Var.g(X1, rb0Var);
        addView(de0Var, que.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        hn hnVar = new hn(activity, false, false, false);
        this.e = hnVar;
        hnVar.n = false;
        hnVar.getDrawable().r(true, false);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setText(cec.r(X1));
        nrb.U(hnVar, pqb.G6, kqbVar);
        hnVar.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar, que.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        hn hnVar2 = new hn(activity, false, false, false);
        this.f = hnVar2;
        hnVar2.n = false;
        hnVar2.getDrawable().r(true, false);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setText(sc6.M0(2131753685, null));
        nrb.U(hnVar2, pqb.Xe, kqbVar);
        hnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar2, que.o(-1, 17));
        addView(linearLayout, que.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        mj2 mj2Var = new mj2(activity);
        this.h = mj2Var;
        mj2Var.getDrawable().r(true, true);
        mj2Var.b(0.75f, 350L, t43.h);
        mj2Var.setScaleProperty(0.6f);
        mj2Var.setTypeface(gl.o());
        int M = gl.M(14.0f);
        int i2 = pqb.Fi;
        int v0 = pqb.v0(i2, kqbVar);
        int v = pqb.v(pqb.v0(i2, kqbVar), pqb.p1(0.12f, -1));
        hf0 i0 = pqb.i0(M, M, M, M, v0, v, v);
        jrb M2 = nrb.M(i2);
        mj2Var.setBackground(i0);
        nrb.j(mj2Var, i0, M2, null, kqbVar);
        mj2Var.setTextSize(gl.M(14.0f));
        mj2Var.setGravity(5);
        nrb.U(mj2Var, pqb.Ji, kqbVar);
        mj2Var.setPadding(gl.M(13.0f), 0, gl.M(13.0f), 0);
        mj2Var.setOnClickListener(new k1(this, (byte) 25));
        mj2Var.setOnWidthUpdatedListener(new x31(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        mj2Var.setText(sc6.M0(i, null));
        addView(mj2Var, que.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        int i3 = pqb.i6;
        hf0 N = pqb.N(pqb.v0(i3, kqbVar), 0, 0);
        jrb M3 = nrb.M(i3);
        imageView.setBackground(N);
        nrb.j(imageView, N, null, M3, kqbVar);
        nrb.s(imageView, pqb.Ue, kqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, cv1Var, kqbVar, (byte) 11));
        addView(imageView, que.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(j2));
        rb0 rb0Var = this.b;
        rb0Var.q(X1);
        this.c.g(X1, rb0Var);
        this.e.setText(cec.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(sc6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(sc6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        mj2 mj2Var = this.h;
        float c = mj2Var.getDrawable().c() + f + mj2Var.getPaddingLeft() + mj2Var.getPaddingRight() + gl.M(12.0f);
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
