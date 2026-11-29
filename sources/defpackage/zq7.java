package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Switch;
public class zq7 extends FrameLayout {
    public final TextView a;
    public final jo b;
    public final TextView c;
    public final ImageView d;
    public final yq7 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final byte r;
    public boolean s;

    public zq7(Context context, int i, int i2, boolean z, wqb wqbVar) {
        super(context);
        int i3;
        int i4;
        int i5;
        float f;
        float f2;
        int i6;
        int i7;
        int i8;
        float f3;
        int i9;
        float f4;
        int i10;
        int i11;
        int i12;
        float f5;
        float f6;
        int i13;
        int i14;
        int i15;
        this.h = true;
        setWillNotDraw(false);
        this.r = i2;
        if (z) {
            ImageView imageView = new ImageView(context);
            this.d = imageView;
            imageView.setFocusable(false);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            if (nd6.a0) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            addView(imageView, dve.d(48, 48.0f, i15 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, brb.G6, wqbVar);
        um8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = nd6.a0;
        if (z2) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i16 = i4 | 48;
        if (z2) {
            f = 80.0f;
        } else {
            if (z) {
                i5 = 64;
            } else {
                i5 = i;
            }
            f = i5;
        }
        int i17 = (i2 - 70) / 2;
        float f7 = i17 + 13;
        if (z2) {
            if (z) {
                i14 = 64;
            } else {
                i14 = i;
            }
            f2 = i14;
        } else {
            f2 = 80.0f;
        }
        addView(textView, dve.d(-1, -2.0f, i16, f, f7, f2, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.b = joVar;
        joVar.b(0.55f, 320L, r53.h);
        int i18 = brb.z6;
        asb.U(joVar, i18, wqbVar);
        joVar.setTextSize(hm.L(13.0f));
        if (nd6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        joVar.setGravity(i6);
        joVar.setPadding(0, 0, 0, 0);
        joVar.setEllipsizeByGradient(true);
        boolean z3 = nd6.a0;
        if (z3) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        int i19 = i7 | 48;
        if (z3) {
            f3 = 80.0f;
        } else {
            if (z) {
                i8 = 64;
            } else {
                i8 = i;
            }
            f3 = i8;
        }
        if (z) {
            i9 = 2;
        } else {
            i9 = 0;
        }
        float f8 = (29 - i9) + i17;
        if (z3) {
            if (z) {
                i13 = 64;
            } else {
                i13 = i;
            }
            f4 = i13;
        } else {
            f4 = 80.0f;
        }
        addView(joVar, dve.d(-1, -2.0f, i19, f3, f8, f4, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        asb.X(textView2, i18, wqbVar);
        textView2.setTextSize(1, 13.0f);
        if (nd6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        textView2.setGravity(i10);
        textView2.setLines(0);
        textView2.setMaxLines(0);
        textView2.setSingleLine(false);
        textView2.setEllipsize(null);
        textView2.setPadding(0, 0, 0, 0);
        textView2.setVisibility(8);
        boolean z4 = nd6.a0;
        if (z4) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        int i20 = i11 | 48;
        if (z4) {
            f5 = 80.0f;
        } else {
            if (z) {
                i12 = 64;
            } else {
                i12 = i;
            }
            f5 = i12;
        }
        float f9 = (38 - (z ? 2 : 0)) + i17;
        if (z4) {
            f6 = z ? 64 : i;
        } else {
            f6 = 80.0f;
        }
        addView(textView2, dve.d(-2, -2.0f, i20, f5, f9, f6, 0.0f));
        yq7 yq7Var = new yq7(this, context, wqbVar);
        this.e = yq7Var;
        int i21 = brb.M6;
        int i22 = brb.N6;
        int i23 = brb.d6;
        yq7Var.d(i21, i22, i23, i23);
        addView(yq7Var, dve.d(37, 40.0f, (nd6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        yq7Var.setFocusable(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
        this.a.setText(charSequence);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(i);
            asb.s(imageView, brb.J5, null, PorterDuff.Mode.MULTIPLY);
        }
        boolean z5 = this.s;
        yq7 yq7Var = this.e;
        yq7Var.b(i2, z, z5);
        setMultiline(z2);
        boolean z6 = this.n;
        jo joVar = this.b;
        TextView textView = this.c;
        if (z6) {
            textView.setText(charSequence2);
        } else {
            joVar.c(charSequence2, z4, true);
        }
        if (this.n) {
            joVar = textView;
        }
        joVar.setVisibility(0);
        yq7Var.setContentDescription(charSequence);
        this.f = z3;
    }

    public Switch getCheckBox() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x;
        int D;
        float f;
        float L;
        int i;
        if (this.f) {
            boolean z = nd6.a0;
            float f2 = 20.0f;
            ImageView imageView = this.d;
            if (z) {
                L = 0.0f;
            } else {
                if (imageView != null) {
                    f = 64.0f;
                } else {
                    f = 20.0f;
                }
                L = hm.L(f);
            }
            float f3 = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                if (imageView != null) {
                    f2 = 64.0f;
                }
                i = hm.L(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
        if (this.h) {
            if (nd6.a0) {
                x = hm.L(76.0f);
            } else {
                x = ow6.x(76.0f, getMeasuredWidth(), 1);
            }
            canvas.drawRect(x, um8.D(22.0f, getMeasuredHeight(), 2), x + 2, hm.L(22.0f) + D, brb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.getText());
        if (this.n) {
            TextView textView = this.c;
            if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                sb.append("\n");
                sb.append(textView.getText());
            }
        } else {
            jo joVar = this.b;
            if (joVar != null && !TextUtils.isEmpty(joVar.getText())) {
                sb.append("\n");
                sb.append(joVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.h);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.n) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(this.r), 1073741824));
        }
    }

    public void setAnimationsEnabled(boolean z) {
        this.s = z;
    }

    public void setChecked(boolean z) {
        this.e.c(z, true);
    }

    public void setDrawLine(boolean z) {
        this.h = z;
    }

    public void setMultiline(boolean z) {
        this.n = z;
        jo joVar = this.b;
        TextView textView = this.c;
        if (z) {
            textView.setVisibility(0);
            joVar.setVisibility(8);
            textView.setPadding(0, 0, 0, hm.L(14.0f));
            return;
        }
        textView.setVisibility(8);
        joVar.setVisibility(0);
        joVar.setPadding(0, 0, 0, 0);
    }

    public void setValue(CharSequence charSequence) {
        if (this.n) {
            this.c.setText(charSequence);
        } else {
            this.b.c(charSequence, true, true);
        }
    }

    public int a(int i) {
        return i;
    }

    public zq7(Context context) {
        this(context, 21, 70, false, null);
    }
}
