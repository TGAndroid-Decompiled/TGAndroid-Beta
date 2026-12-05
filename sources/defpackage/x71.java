package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class x71 extends FrameLayout implements nt7 {
    public s71 a;
    public final hvb b;
    public final TextView c;
    public final vn d;
    public final bf0 e;
    public boolean f;
    public boolean h;
    public di2 n;

    public x71(Context context, hvb hvbVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = hvbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        jwb.X(textView, lvb.G6, hvbVar);
        boolean z = ag6.a0;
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
        addView(textView, j0f.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        vn vnVar = new vn(context, true, true, !ag6.a0);
        this.d = vnVar;
        vnVar.b(0.55f, 320L, j63.h);
        vnVar.setTextSize(pl.M(16.0f));
        if (ag6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        vnVar.setGravity(i3 | 16);
        jwb.U(vnVar, lvb.I6, hvbVar);
        boolean z2 = ag6.a0;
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
        addView(vnVar, j0f.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        bf0 bf0Var = new bf0(context);
        this.e = bf0Var;
        bf0Var.getAvatarDrawable().p = 0.8f;
        addView(bf0Var, j0f.d(38, 38.0f, (ag6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == rt7.n4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
        }
    }

    public bf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public vn getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        vn vnVar = this.d;
        if (vnVar != null && vnVar.getVisibility() == 0) {
            str = "\n" + ((Object) vnVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pl.M(34.0f);
        int i3 = measuredWidth / 2;
        bf0 bf0Var = this.e;
        if (bf0Var.getVisibility() == 0) {
            bf0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(38.0f), 1073741824));
        }
        vn vnVar = this.d;
        if (vnVar.getVisibility() == 0) {
            vnVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - vnVar.getMeasuredWidth()) - pl.M(8.0f);
        }
        int M = pl.M(12.0f) + vnVar.getMeasuredWidth();
        boolean z = ag6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        di2 di2Var = this.n;
        if (di2Var != null) {
            di2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), 1073741824));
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
        vn vnVar = this.d;
        if (vnVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            vnVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
