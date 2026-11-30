package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yua extends FrameLayout implements d94, qrb {
    public final trb a;
    public final FrameLayout b;
    public final hz4 c;
    public final de0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final fm0 r;
    public boolean s;
    public wua w;

    public yua(Context context, trb trbVar) {
        super(context);
        this.r = new fm0(0, this, v43.h, 320L, false);
        this.a = trbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        hz4 hz4Var = new hz4(frameLayout, trbVar, true);
        this.c = hz4Var;
        frameLayout.setBackground(hz4Var);
        hz4Var.x = true;
        addView(frameLayout, rwe.e(-1, -1, 119));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.getImageReceiver().M(0);
        addView(de0Var, rwe.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, rwe.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(hl.M(5.0f), hl.M(1.0f), hl.M(5.0f), hl.M(1.0f));
        textView2.setBackground(xrb.b0(hl.M(10.0f), 285212671));
        addView(textView2, rwe.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        a();
    }

    public final void a() {
        int f;
        hz4 hz4Var = this.c;
        hz4Var.A = null;
        Integer num = this.h;
        fm0 fm0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = xrb.v(xrb.w0(null, xrb.d6, false), xrb.p1(hl.S1(0.15f, 1.0f, fm0Var.e), this.h.intValue()));
            hz4Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(fn2.f(fm0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = xrb.d6;
            int w0 = xrb.w0(null, i, false);
            int i2 = xrb.G6;
            int f2 = fn2.f(fm0Var.e, fn2.f(0.05f, w0, xrb.w0(null, i2, false)), xrb.w0(null, xrb.Fi, false));
            textView.setTextColor(fn2.f(fm0Var.e, fn2.f(0.5f, xrb.w0(null, i, false), xrb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = fn2.f(0.5f, fn2.o(this.w.a.center_color, 255), fn2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (xrb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        de0 de0Var = this.d;
        if (document == null) {
            de0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = zc4.x(document.thumbs, hl.M(100.0f), false, null, false);
            dkb f = yp3.f(document, xrb.a7, 0.3f, null);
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
            de0Var.setLayoutParams(rwe.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            de0Var.k(mp5.b(document), sb2, mp5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        wua wuaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((wuaVar = this.w) != null && wuaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
