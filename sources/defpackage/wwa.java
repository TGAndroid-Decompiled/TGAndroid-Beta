package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wwa extends FrameLayout implements ta4, ptb {
    public final stb a;
    public final FrameLayout b;
    public final z05 c;
    public final bf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final dn0 r;
    public boolean s;
    public uwa w;

    public wwa(Context context, stb stbVar) {
        super(context);
        this.r = new dn0(0, this, k63.h, 320L, false);
        this.a = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        z05 z05Var = new z05(frameLayout, stbVar, true);
        this.c = z05Var;
        frameLayout.setBackground(z05Var);
        z05Var.x = true;
        addView(frameLayout, sye.e(-1, -1, 119));
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.getImageReceiver().M(0);
        addView(bf0Var, sye.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, sye.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(pl.M(5.0f), pl.M(1.0f), pl.M(5.0f), pl.M(1.0f));
        textView2.setBackground(wtb.b0(pl.M(10.0f), 285212671));
        addView(textView2, sye.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        a();
    }

    public final void a() {
        int f;
        z05 z05Var = this.c;
        z05Var.A = null;
        Integer num = this.h;
        dn0 dn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = wtb.v(wtb.w0(null, wtb.d6, false), wtb.p1(pl.T1(0.15f, 1.0f, dn0Var.e), this.h.intValue()));
            z05Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(mo2.f(dn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = wtb.d6;
            int w0 = wtb.w0(null, i, false);
            int i2 = wtb.G6;
            int f2 = mo2.f(dn0Var.e, mo2.f(0.05f, w0, wtb.w0(null, i2, false)), wtb.w0(null, wtb.Fi, false));
            textView.setTextColor(mo2.f(dn0Var.e, mo2.f(0.5f, wtb.w0(null, i, false), wtb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = mo2.f(0.5f, mo2.o(this.w.a.center_color, 255), mo2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (wtb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        bf0 bf0Var = this.d;
        if (document == null) {
            bf0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = qe4.x(document.thumbs, pl.M(100.0f), false, null, false);
            cmb f = nr3.f(document, wtb.a7, 0.3f, null);
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append("_");
            sb.append(i);
            if (z) {
                str = "_nolimit_pcache";
            } else {
                str = "";
            }
            sb.append(str);
            String sb2 = sb.toString();
            int i2 = (80 - i) / 2;
            bf0Var.setLayoutParams(sye.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            bf0Var.k(er5.b(document), sb2, er5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        uwa uwaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((uwaVar = this.w) != null && uwaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
