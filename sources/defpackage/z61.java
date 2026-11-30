package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class z61 extends FrameLayout implements ap7 {
    public u61 a;
    public final kqb b;
    public final TextView c;
    public final hn d;
    public final de0 e;
    public boolean f;
    public boolean h;
    public xg2 n;

    public z61(Context context, kqb kqbVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        this.b = kqbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        nrb.X(textView, pqb.G6, kqbVar);
        boolean z = sc6.a0;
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
        addView(textView, que.d(-1, -1.0f, i5, f, 0.0f, f2, 0.0f));
        hn hnVar = new hn(context, true, true, !sc6.a0);
        this.d = hnVar;
        hnVar.b(0.55f, 320L, t43.h);
        hnVar.setTextSize(gl.M(16.0f));
        if (sc6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        hnVar.setGravity(i3 | 16);
        nrb.U(hnVar, pqb.I6, kqbVar);
        boolean z2 = sc6.a0;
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
        addView(hnVar, que.d(-2, -1.0f, i6, f3, 0.0f, f4, 0.0f));
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.getAvatarDrawable().p = 0.8f;
        addView(de0Var, que.d(38, 38.0f, (sc6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i == ep7.l4 && (textView = this.c) != null) {
            textView.invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
        }
    }

    public de0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public hn getValueTextView() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        hn hnVar = this.d;
        if (hnVar != null && hnVar.getVisibility() == 0) {
            str = "\n" + ((Object) hnVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - gl.M(34.0f);
        int i3 = measuredWidth / 2;
        de0 de0Var = this.e;
        if (de0Var.getVisibility() == 0) {
            de0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(38.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(38.0f), 1073741824));
        }
        hn hnVar = this.d;
        if (hnVar.getVisibility() == 0) {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            measuredWidth = (measuredWidth - hnVar.getMeasuredWidth()) - gl.M(8.0f);
        }
        int M = gl.M(12.0f) + hnVar.getMeasuredWidth();
        boolean z = sc6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        xg2 xg2Var = this.n;
        if (xg2Var != null) {
            xg2Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824));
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
        hn hnVar = this.d;
        if (hnVar.getVisibility() == 0) {
            if (!z && this.h) {
                f2 = 0.5f;
            }
            hnVar.setAlpha(f2);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
