package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yn8 extends FrameLayout {
    public final byte a = 1;
    public final zn8 b;

    public yn8(Context context, trb trbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, rwe.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        vsb.Y(textView, vsb.g(xrb.G6, 100), trbVar);
        textView.setTextSize(1, 13.0f);
        jl9.p(textView, 17, null, 2131743503);
        linearLayout.addView(textView, rwe.t(-1, -2, 0, 16, 17, 17, 16));
        zn8 zn8Var = new zn8(trbVar, context, false);
        this.b = zn8Var;
        String M0 = xd6.M0(2131743504, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new gn2(0, context.getDrawable(2131232317)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        zn8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(zn8Var, rwe.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        xn8 xn8Var;
        xn8 xn8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                zn8 zn8Var = this.b;
                if (zn8Var.r && (xn8Var2 = zn8Var.h) != null) {
                    charSequence = xn8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (xn8Var = zn8Var.f) != null) {
                    charSequence = xn8Var.getText();
                }
                if (charSequence != null) {
                    accessibilityNodeInfo.setText(charSequence);
                    if (getContentDescription() == null) {
                        accessibilityNodeInfo.setContentDescription(charSequence);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    public yn8(zn8 zn8Var, Context context) {
        super(context);
        this.b = zn8Var;
    }
}
