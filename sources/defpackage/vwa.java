package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vwa extends FrameLayout implements sa4, otb {
    public final rtb a;
    public final FrameLayout b;
    public final x05 c;
    public final af0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final cn0 r;
    public boolean s;
    public twa w;

    public vwa(Context context, rtb rtbVar) {
        super(context);
        this.r = new cn0(0, this, j63.h, 320L, false);
        this.a = rtbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        x05 x05Var = new x05(frameLayout, rtbVar, true);
        this.c = x05Var;
        frameLayout.setBackground(x05Var);
        x05Var.x = true;
        addView(frameLayout, sye.e(-1, -1, 119));
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.getImageReceiver().M(0);
        addView(af0Var, sye.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, sye.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(ol.M(5.0f), ol.M(1.0f), ol.M(5.0f), ol.M(1.0f));
        textView2.setBackground(wtb.b0(ol.M(10.0f), 285212671));
        addView(textView2, sye.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        a();
    }

    public final void a() {
        int f;
        x05 x05Var = this.c;
        x05Var.A = null;
        Integer num = this.h;
        cn0 cn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = wtb.v(wtb.w0(null, wtb.d6, false), wtb.p1(ol.S1(0.15f, 1.0f, cn0Var.e), this.h.intValue()));
            x05Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(lo2.f(cn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = wtb.d6;
            int w0 = wtb.w0(null, i, false);
            int i2 = wtb.G6;
            int f2 = lo2.f(cn0Var.e, lo2.f(0.05f, w0, wtb.w0(null, i2, false)), wtb.w0(null, wtb.Fi, false));
            textView.setTextColor(lo2.f(cn0Var.e, lo2.f(0.5f, wtb.w0(null, i, false), wtb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = lo2.f(0.5f, lo2.o(this.w.a.center_color, 255), lo2.o(this.w.a.pattern_color, 255));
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
        af0 af0Var = this.d;
        if (document == null) {
            af0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = pe4.x(document.thumbs, ol.M(100.0f), false, null, false);
            bmb f = mr3.f(document, wtb.a7, 0.3f, null);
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
            af0Var.setLayoutParams(sye.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            af0Var.k(cr5.b(document), sb2, cr5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        twa twaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((twaVar = this.w) != null && twaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
