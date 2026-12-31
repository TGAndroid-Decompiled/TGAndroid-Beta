package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class y86 extends FrameLayout {
    public final ysa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public y86(Context context, wue wueVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        ysa ysaVar = new ysa(context);
        this.a = ysaVar;
        ysaVar.setPadding(pm.M(18.0f), pm.M(13.0f), pm.M(50.0f), pm.M(13.0f));
        ysaVar.setTextSize(1, 16.0f);
        ysaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ysaVar.setSingleLine(true);
        bwe.X(ysaVar, ave.A6, wueVar);
        ysaVar.r = false;
        frameLayout.addView(ysaVar, g2i.e(-2, -2, 17));
        int M = pm.M(8.0f);
        int i = ave.Y6;
        int u0 = ave.u0(i, wueVar);
        int i2 = ave.c6;
        int p = en2.p(ave.u0(i2, wueVar), 76);
        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
        xve M2 = bwe.M(i);
        xve g = bwe.g(i2, 76);
        frameLayout.setBackground(h0);
        bwe.j(frameLayout, h0, M2, g, wueVar);
        addView(frameLayout, g2i.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final y86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y86 y86Var = this.b;
                switch (b) {
                    case 0:
                        pm.g(y86Var.d);
                        return;
                    default:
                        pm.g(y86Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231795);
        bwe.s(imageView, ave.d5, wueVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        int M3 = pm.M(20.0f);
        int p2 = en2.p(ave.u0(i2, wueVar), 76);
        imageView.setBackground(ave.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, g2i.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final y86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y86 y86Var = this.b;
                switch (b) {
                    case 0:
                        pm.g(y86Var.d);
                        return;
                    default:
                        pm.g(y86Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = pm.M(18.0f);
        int M2 = pm.M(14.0f);
        int M3 = pm.M(14.0f);
        int M4 = pm.M(18.0f);
        ysa ysaVar = this.a;
        ysaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new rte(obj, 0), 0, spannableStringBuilder.length(), 33);
        ysaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new sm3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = c50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
