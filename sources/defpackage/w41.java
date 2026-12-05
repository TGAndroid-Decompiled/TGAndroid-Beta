package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class w41 extends FrameLayout {
    public float E;
    public final int a;
    public final pc0 b;
    public final bf0 c;
    public final LinearLayout d;
    public final vn e;
    public final vn f;
    public final tk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public w41(bw1 bw1Var, hvb hvbVar, Activity activity) {
        super(activity);
        int i;
        this.a = bw1Var.getCurrentAccount();
        this.r = false;
        bf0 bf0Var = new bf0(activity);
        this.c = bf0Var;
        TLRPC.User X1 = bw1Var.getMessagesController().X1(Long.valueOf(this.w));
        pc0 pc0Var = new pc0((hvb) null);
        this.b = pc0Var;
        pc0Var.q(X1);
        bf0Var.setRoundRadius(pl.M(16.0f));
        bf0Var.g(X1, pc0Var);
        addView(bf0Var, j0f.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        vn vnVar = new vn(activity, false, false, false);
        this.e = vnVar;
        vnVar.n = false;
        vnVar.getDrawable().r(true, false);
        vnVar.setTypeface(pl.o());
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setText(bjc.r(X1));
        jwb.U(vnVar, lvb.G6, hvbVar);
        vnVar.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar, j0f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        vn vnVar2 = new vn(activity, false, false, false);
        this.f = vnVar2;
        vnVar2.n = false;
        vnVar2.getDrawable().r(true, false);
        vnVar2.setTextSize(pl.M(13.0f));
        vnVar2.setText(ag6.M0(2131753685, null));
        jwb.U(vnVar2, lvb.Xe, hvbVar);
        vnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(vnVar2, j0f.o(-1, 17));
        addView(linearLayout, j0f.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        tk2 tk2Var = new tk2(activity);
        this.h = tk2Var;
        tk2Var.getDrawable().r(true, true);
        tk2Var.b(0.75f, 350L, j63.h);
        tk2Var.setScaleProperty(0.6f);
        tk2Var.setTypeface(pl.o());
        int M = pl.M(14.0f);
        int i2 = lvb.Fi;
        int v0 = lvb.v0(i2, hvbVar);
        int v = lvb.v(lvb.v0(i2, hvbVar), lvb.p1(0.12f, -1));
        fg0 i0 = lvb.i0(M, M, M, M, v0, v, v);
        fwb M2 = jwb.M(i2);
        tk2Var.setBackground(i0);
        jwb.j(tk2Var, i0, M2, null, hvbVar);
        tk2Var.setTextSize(pl.M(14.0f));
        tk2Var.setGravity(5);
        jwb.U(tk2Var, lvb.Ji, hvbVar);
        tk2Var.setPadding(pl.M(13.0f), 0, pl.M(13.0f), 0);
        tk2Var.setOnClickListener(new k1(this, (byte) 25));
        tk2Var.setOnWidthUpdatedListener(new v41(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        tk2Var.setText(ag6.M0(i, null));
        addView(tk2Var, j0f.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        int i3 = lvb.i6;
        fg0 N = lvb.N(lvb.v0(i3, hvbVar), 0, 0);
        fwb M3 = jwb.M(i3);
        imageView.setBackground(N);
        jwb.j(imageView, N, null, M3, hvbVar);
        jwb.s(imageView, lvb.Ue, hvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, bw1Var, hvbVar, (byte) 11));
        addView(imageView, j0f.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(j2));
        pc0 pc0Var = this.b;
        pc0Var.q(X1);
        this.c.g(X1, pc0Var);
        this.e.setText(bjc.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(ag6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(ag6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        tk2 tk2Var = this.h;
        float c = tk2Var.getDrawable().c() + f + tk2Var.getPaddingLeft() + tk2Var.getPaddingRight() + pl.M(12.0f);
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
