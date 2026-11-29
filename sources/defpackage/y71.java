package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class y71 extends FrameLayout implements kp7 {
    public t71 a;
    public final wqb b;
    public final TextView c;
    public final jo d;
    public final df0 e;
    public boolean f;
    public boolean h;
    public vh2 n;

    public y71(Context context, wqb wqbVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = wqbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        asb.X(textView, brb.G6, wqbVar);
        boolean z = nd6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i5 = i2 | 48;
        if (z) {
            f = 21.0f;
        } else {
            f = 72.0f;
        }
        if (z) {
            f2 = 72.0f;
        } else {
            f2 = 21.0f;
        }
        addView(textView, dve.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        jo joVar = new jo(context, true, true, !nd6.a0);
        this.d = joVar;
        joVar.b(0.55f, 320L, r53.h);
        joVar.setTextSize(hm.L(16.0f));
        if (nd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        joVar.setGravity(i3 | 16);
        asb.U(joVar, brb.I6, wqbVar);
        boolean z2 = nd6.a0;
        if (z2) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        int i6 = i4 | 48;
        if (z2) {
            f3 = 21.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 21.0f;
        }
        addView(joVar, dve.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        df0 df0Var = new df0(context);
        this.e = df0Var;
        df0Var.getAvatarDrawable().p = 0.8f;
        addView(df0Var, dve.d(38, 38.0f, (nd6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == op7.l4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float L;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(72.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
    }

    public df0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public jo getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        jo joVar = this.d;
        if (joVar != null && joVar.getVisibility() == 0) {
            str = "\n" + ((Object) joVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - hm.L(34.0f);
        int i3 = measuredWidth / 2;
        df0 df0Var = this.e;
        if (df0Var.getVisibility() == 0) {
            df0Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(38.0f), 1073741824));
        }
        jo joVar = this.d;
        if (joVar.getVisibility() == 0) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - joVar.getMeasuredWidth()) - hm.L(8.0f);
        }
        int L = hm.L(12.0f) + joVar.getMeasuredWidth();
        boolean z = nd6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = L;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = L;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - L, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        vh2 vh2Var = this.n;
        if (vh2Var != null) {
            vh2Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), 1073741824));
        }
    }

    public void setCanDisable(boolean z) {
        this.h = z;
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        super.setEnabled(z);
        float f2 = 1.0f;
        if (!z && this.h) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        this.c.setAlpha(f);
        jo joVar = this.d;
        if (joVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            joVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
