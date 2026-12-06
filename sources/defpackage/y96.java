package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class y96 extends FrameLayout {
    public final hxa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public y96(Context context, nvb nvbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        hxa hxaVar = new hxa(context);
        this.a = hxaVar;
        hxaVar.setPadding(ul.M(18.0f), ul.M(13.0f), ul.M(50.0f), ul.M(13.0f));
        hxaVar.setTextSize(1, 16.0f);
        hxaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        hxaVar.setSingleLine(true);
        qwb.X(hxaVar, svb.G6, nvbVar);
        hxaVar.r = false;
        frameLayout.addView(hxaVar, n0f.e(-2, -2, 17));
        int M = ul.M(8.0f);
        int i = svb.e7;
        int w0 = svb.w0(i, nvbVar);
        int i2 = svb.i6;
        int o = qo2.o(svb.w0(i2, nvbVar), 76);
        kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
        mwb M2 = qwb.M(i);
        mwb g = qwb.g(i2, 76);
        frameLayout.setBackground(i0);
        qwb.j(frameLayout, i0, M2, g, nvbVar);
        addView(frameLayout, n0f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final y96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y96 y96Var = this.b;
                switch (b) {
                    case 0:
                        ul.g(y96Var.d);
                        return;
                    default:
                        ul.g(y96Var.d);
                        return;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(2131231789);
        qwb.s(imageView, svb.j5, nvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        int M3 = ul.M(20.0f);
        int o2 = qo2.o(svb.w0(i2, nvbVar), 76);
        imageView.setBackground(svb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, n0f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final y96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y96 y96Var = this.b;
                switch (b) {
                    case 0:
                        ul.g(y96Var.d);
                        return;
                    default:
                        ul.g(y96Var.d);
                        return;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = ul.M(18.0f);
        int M2 = ul.M(14.0f);
        int M3 = ul.M(14.0f);
        int M4 = ul.M(18.0f);
        hxa hxaVar = this.a;
        hxaVar.setPadding(M, M2, M3, M4);
        ?? obj = new Object();
        obj.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new kub(obj, 0), 0, spannableStringBuilder.length(), 33);
        hxaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new hn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = f10.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
