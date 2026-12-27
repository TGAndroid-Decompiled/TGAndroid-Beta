package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class w91 extends FrameLayout implements a38 {
    public q91 a;
    public final krd b;
    public final TextView c;
    public final ip d;
    public final vg0 e;
    public boolean f;
    public boolean h;
    public wk2 n;

    public w91(Context context, krd krdVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = krdVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        qsd.X(textView, ord.A6, krdVar);
        boolean z = qo6.a0;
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
        addView(textView, tzg.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        ip ipVar = new ip(context, true, true, !qo6.a0);
        this.d = ipVar;
        ipVar.b(0.55f, 320L, d93.h);
        ipVar.setTextSize(an.M(16.0f));
        if (qo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        ipVar.setGravity(i3 | 16);
        qsd.U(ipVar, ord.C6, krdVar);
        boolean z2 = qo6.a0;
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
        addView(ipVar, tzg.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.getAvatarDrawable().p = 0.8f;
        addView(vg0Var, tzg.d(38, 38.0f, (qo6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == e38.r4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
    }

    public vg0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public ip getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        ip ipVar = this.d;
        if (ipVar != null && ipVar.getVisibility() == 0) {
            str = "\n" + ((Object) ipVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(34.0f);
        int i3 = measuredWidth / 2;
        vg0 vg0Var = this.e;
        if (vg0Var.getVisibility() == 0) {
            vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(38.0f), 1073741824));
        }
        ip ipVar = this.d;
        if (ipVar.getVisibility() == 0) {
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - ipVar.getMeasuredWidth()) - an.M(8.0f);
        }
        int M = an.M(12.0f) + ipVar.getMeasuredWidth();
        boolean z = qo6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        wk2 wk2Var = this.n;
        if (wk2Var != null) {
            wk2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), 1073741824));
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
        ip ipVar = this.d;
        if (ipVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            ipVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
