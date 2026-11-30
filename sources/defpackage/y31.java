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
    public final in e;
    public final in f;
    public final nj2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public y31(cv1 cv1Var, trb trbVar, Activity activity) {
        super(activity);
        int i;
        this.a = cv1Var.getCurrentAccount();
        this.r = false;
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        TLRPC.User X1 = cv1Var.getMessagesController().X1(Long.valueOf(this.w));
        rb0 rb0Var = new rb0((trb) null);
        this.b = rb0Var;
        rb0Var.q(X1);
        de0Var.setRoundRadius(hl.M(16.0f));
        de0Var.g(X1, rb0Var);
        addView(de0Var, rwe.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        in inVar = new in(activity, false, false, false);
        this.e = inVar;
        inVar.n = false;
        inVar.getDrawable().r(true, false);
        inVar.setTypeface(hl.o());
        inVar.setTextSize(hl.M(14.0f));
        inVar.setText(jfc.r(X1));
        vsb.U(inVar, xrb.G6, trbVar);
        inVar.setEllipsizeByGradient(true);
        linearLayout.addView(inVar, rwe.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        in inVar2 = new in(activity, false, false, false);
        this.f = inVar2;
        inVar2.n = false;
        inVar2.getDrawable().r(true, false);
        inVar2.setTextSize(hl.M(13.0f));
        inVar2.setText(xd6.M0(2131753685, null));
        vsb.U(inVar2, xrb.Xe, trbVar);
        inVar2.setEllipsizeByGradient(true);
        linearLayout.addView(inVar2, rwe.o(-1, 17));
        addView(linearLayout, rwe.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        nj2 nj2Var = new nj2(activity);
        this.h = nj2Var;
        nj2Var.getDrawable().r(true, true);
        nj2Var.b(0.75f, 350L, v43.h);
        nj2Var.setScaleProperty(0.6f);
        nj2Var.setTypeface(hl.o());
        int M = hl.M(14.0f);
        int i2 = xrb.Fi;
        int v0 = xrb.v0(i2, trbVar);
        int v = xrb.v(xrb.v0(i2, trbVar), xrb.p1(0.12f, -1));
        hf0 i0 = xrb.i0(M, M, M, M, v0, v, v);
        rsb M2 = vsb.M(i2);
        nj2Var.setBackground(i0);
        vsb.j(nj2Var, i0, M2, null, trbVar);
        nj2Var.setTextSize(hl.M(14.0f));
        nj2Var.setGravity(5);
        vsb.U(nj2Var, xrb.Ji, trbVar);
        nj2Var.setPadding(hl.M(13.0f), 0, hl.M(13.0f), 0);
        nj2Var.setOnClickListener(new k1(this, (byte) 25));
        nj2Var.setOnWidthUpdatedListener(new x31(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        nj2Var.setText(xd6.M0(i, null));
        addView(nj2Var, rwe.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        int i3 = xrb.i6;
        hf0 N = xrb.N(xrb.v0(i3, trbVar), 0, 0);
        rsb M3 = vsb.M(i3);
        imageView.setBackground(N);
        vsb.j(imageView, N, null, M3, trbVar);
        vsb.s(imageView, xrb.Ue, trbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, cv1Var, trbVar, (byte) 11));
        addView(imageView, rwe.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(j2));
        rb0 rb0Var = this.b;
        rb0Var.q(X1);
        this.c.g(X1, rb0Var);
        this.e.setText(jfc.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(xd6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(xd6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        nj2 nj2Var = this.h;
        float c = nj2Var.getDrawable().c() + f + nj2Var.getPaddingLeft() + nj2Var.getPaddingRight() + hl.M(12.0f);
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
