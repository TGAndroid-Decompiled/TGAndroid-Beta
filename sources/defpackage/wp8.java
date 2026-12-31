package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class wp8 extends FrameLayout {
    public final byte a = 1;
    public final xp8 b;

    public wp8(Context context, wue wueVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, g2i.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        bwe.Y(textView, bwe.g(ave.A6, 100), wueVar);
        textView.setTextSize(1, 13.0f);
        dd8.o(textView, 17, null, 2131743269);
        linearLayout.addView(textView, g2i.t(-1, -2, 0, 16, 17, 17, 16));
        xp8 xp8Var = new xp8(wueVar, context, false);
        this.b = xp8Var;
        String M0 = rf6.M0(2131743270, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new fn2(0, context.getDrawable(2131232324)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        xp8Var.n.setText(spannableStringBuilder);
        linearLayout.addView(xp8Var, g2i.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        vp8 vp8Var;
        vp8 vp8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                xp8 xp8Var = this.b;
                if (xp8Var.w && (vp8Var2 = xp8Var.r) != null) {
                    charSequence = vp8Var2.getText();
                } else {
                    charSequence = null;
                }
                if (charSequence == null && (vp8Var = xp8Var.n) != null) {
                    charSequence = vp8Var.getText();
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

    public wp8(xp8 xp8Var, Context context) {
        super(context);
        this.b = xp8Var;
    }
}
