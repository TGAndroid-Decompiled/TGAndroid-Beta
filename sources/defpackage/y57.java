package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class y57 extends LinearLayout implements evb {
    public ShapeDrawable a;
    public final hvb b;
    public final bf0 c;
    public final pc0 d;
    public final TextView e;
    public final TextView f;

    public y57(hvb hvbVar, Context context, boolean z) {
        super(context);
        fwb M;
        this.d = new pc0((hvb) null);
        this.b = hvbVar;
        setOrientation(0);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(28.0f));
        addView(bf0Var, j0f.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = lvb.G6;
        jwb.X(textView, i, hvbVar);
        linearLayout.addView(textView, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        if (z) {
            M = jwb.K(0.5f, i);
        } else {
            M = jwb.M(lvb.z6);
        }
        jwb.Y(textView2, M, hvbVar);
        linearLayout.addView(textView2, j0f.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        bf0 bf0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = lvb.b0(pl.M(28.0f), lvb.v0(lvb.Fi, this.b));
            this.a = b0;
            qo2 qo2Var = new qo2(b0, getContext().getResources().getDrawable(2131231837).mutate());
            qo2Var.s = pl.M(-0.66f);
            qo2Var.w = 0;
            int M = pl.M(20.0f);
            int M2 = pl.M(20.0f);
            qo2Var.e = M;
            qo2Var.f = M2;
            bf0Var.setImageDrawable(qo2Var);
            textView2.setText(ag6.a0(null, null, 2131749090, str));
            textView.setText(ag6.M0(2131749091, null));
            return;
        }
        pc0 pc0Var = this.d;
        pc0Var.p(chat);
        bf0Var.g(chat, pc0Var);
        StringBuilder l = a10.l(str, "@");
        l.append(ne2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.a0(null, null, 2131749088, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        pi4 pi4Var = new pi4(8);
        pi4Var.f = lvb.w0(null, lvb.Ck, false);
        pi4Var.n = false;
        spannableStringBuilder.setSpan(pi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(ag6.M0(2131749089, null));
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
                lvb.A1(lvb.v0(lvb.Fi, this.b), shapeDrawable);
                bf0 bf0Var = this.c;
                if (bf0Var != null) {
                    bf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
