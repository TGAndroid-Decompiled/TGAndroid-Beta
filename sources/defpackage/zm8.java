package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zm8 extends FrameLayout {
    public final byte a = 0;
    public final an8 b;

    public zm8(Context context, wqb wqbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, dve.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        asb.Y(textView, asb.g(brb.G6, 100), wqbVar);
        textView.setTextSize(1, 13.0f);
        mk9.q(textView, 17, null, 2131743479);
        linearLayout.addView(textView, dve.t(-1, -2, 0, 16, 17, 17, 16));
        an8 an8Var = new an8(wqbVar, context, false);
        this.b = an8Var;
        String M0 = nd6.M0(2131743480, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new do2(0, context.getDrawable(2131232315)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        an8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(an8Var, dve.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        ym8 ym8Var;
        ym8 ym8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                an8 an8Var = this.b;
                if (an8Var.r && (ym8Var2 = an8Var.h) != null) {
                    charSequence = ym8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (ym8Var = an8Var.f) != null) {
                    charSequence = ym8Var.getText();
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

    public zm8(an8 an8Var, Context context) {
        super(context);
        this.b = an8Var;
    }
}
