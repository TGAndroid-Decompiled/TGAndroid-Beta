package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class z87 extends LinearLayout implements h0c {
    public ShapeDrawable a;
    public final k0c b;
    public final mf0 c;
    public final ad0 d;
    public final TextView e;
    public final TextView f;

    public z87(k0c k0cVar, Context context, boolean z) {
        super(context);
        n1c M;
        this.d = new ad0((k0c) null);
        this.b = k0cVar;
        setOrientation(0);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        addView(mf0Var, n6f.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n6f.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = p0c.A6;
        r1c.X(textView, i, k0cVar);
        linearLayout.addView(textView, n6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = r1c.K(0.5f, i);
        } else {
            M = r1c.M(p0c.t6);
        }
        r1c.Y(textView2, M, k0cVar);
        linearLayout.addView(textView2, n6f.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        mf0 mf0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = p0c.Z(bm.M(28.0f), p0c.u0(p0c.xi, this.b));
            this.a = Z;
            jp2 jp2Var = new jp2(Z, getContext().getResources().getDrawable(2131231842).mutate());
            jp2Var.s = bm.M(-0.66f);
            jp2Var.w = 0;
            int M = bm.M(20.0f);
            int M2 = bm.M(20.0f);
            jp2Var.e = M;
            jp2Var.f = M2;
            mf0Var.setImageDrawable(jp2Var);
            textView2.setText(wi6.a0(null, null, 2131749016, str));
            textView.setText(wi6.M0(2131749017, null));
            return;
        }
        ad0 ad0Var = this.d;
        ad0Var.p(chat);
        mf0Var.g(chat, ad0Var);
        StringBuilder m = o40.m(str, "@");
        m.append(bf2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.a0(null, null, 2131749014, m.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4(8);
        ij4Var.f = p0c.v0(null, p0c.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(wi6.M0(2131749015, null));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.a;
            if (shapeDrawable != null) {
                p0c.A1(p0c.u0(p0c.xi, this.b), shapeDrawable);
                mf0 mf0Var = this.c;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
