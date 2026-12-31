package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.Components.FragmentContextView;
public final class xr4 extends y30 {
    public final byte H;
    public final Context I;
    public final FragmentContextView J;

    public xr4(FragmentContextView fragmentContextView, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = fragmentContextView;
        this.I = context2;
    }

    @Override
    public final TextView a() {
        byte b = this.H;
        FragmentContextView fragmentContextView = this.J;
        Context context = this.I;
        switch (b) {
            case 0:
                TextView textView = new TextView(context);
                textView.setMaxLines(1);
                textView.setLines(1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(19);
                wue wueVar = fragmentContextView.t0;
                int i = fragmentContextView.a0;
                if (i != 0 && i != 2) {
                    if (i == 4) {
                        textView.setGravity(51);
                        bwe.X(textView, ave.n7, wueVar);
                        textView.setTypeface(pm.o());
                        textView.setTextSize(1, 15.0f);
                    } else if (i == 1 || i == 3) {
                        textView.setGravity(19);
                        bwe.X(textView, ave.u7, wueVar);
                        textView.setTypeface(pm.o());
                        textView.setTextSize(1, 14.0f);
                    }
                } else {
                    textView.setGravity(19);
                    textView.setTypeface(Typeface.DEFAULT);
                    textView.setTextSize(1, 15.0f);
                }
                return textView;
            default:
                TextView textView2 = new TextView(context);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(3);
                textView2.setTextSize(1, 13.0f);
                bwe.X(textView2, ave.r7, fragmentContextView.t0);
                return textView2;
        }
    }
}
