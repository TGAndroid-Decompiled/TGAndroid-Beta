package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public class wxb extends FrameLayout implements h0c {
    public final dg1 a;
    public final rd6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final k0c s;
    public int w;

    public wxb(int i, k0c k0cVar, Context context) {
        super(context);
        int i2;
        this.c = p0c.D6;
        this.e = 10;
        this.f = 17;
        this.s = k0cVar;
        rd6 rd6Var = new rd6(this);
        this.b = rd6Var;
        dg1 dg1Var = new dg1(this, context, rd6Var, k0cVar);
        this.a = dg1Var;
        dg1Var.setTextSize(1, 14.0f);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        dg1Var.setGravity(i2);
        dg1Var.setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
        dg1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = p0c.v6;
        r1c.X(dg1Var, i3, k0cVar);
        int u0 = p0c.u0(i3, k0cVar);
        this.w = u0;
        dg1Var.setEmojiColor(u0);
        r1c.G(dg1Var, this.c, k0cVar);
        dg1Var.setImportantForAccessibility(2);
        float f = i;
        addView(dg1Var, n6f.d(-1, -2.0f, (wi6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = wi6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        dg1 dg1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(dg1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        dg1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public ud6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rd6 rd6Var = this.b;
        if (rd6Var != null) {
            canvas.save();
            dg1 dg1Var = this.a;
            canvas.translate(dg1Var.getLeft(), dg1Var.getTop());
            if (rd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextView.class.getName());
        accessibilityNodeInfo.setText(this.r);
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3 = this.h;
        if (i3 == -1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 1073741824);
        } else if (i3 != 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(this.h), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        }
    }

    public void setBottomPadding(int i) {
        this.f = i;
    }

    public void setFixedSize(int i) {
        this.h = i;
    }

    public void setLinkTextColorKey(int i) {
        this.c = i;
    }

    public void setLinkTextRippleColor(Integer num) {
        this.d = num;
    }

    public void setText(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.r)) {
            this.r = charSequence;
            dg1 dg1Var = this.a;
            if (charSequence == null) {
                dg1Var.setPadding(0, bm.M(2.0f), 0, 0);
            } else {
                dg1Var.setPadding(0, bm.M(this.e), 0, bm.M(this.f));
            }
            SpannableString spannableString = null;
            if (charSequence != null) {
                int length = charSequence.length();
                for (int i = 0; i < length - 1; i++) {
                    if (charSequence.charAt(i) == '\n') {
                        int i2 = i + 1;
                        if (charSequence.charAt(i2) == '\n') {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence);
                            }
                            spannableString.setSpan(new AbsoluteSizeSpan(10, true), i2, i + 2, 33);
                        }
                    }
                }
            }
            if (spannableString != null) {
                charSequence = spannableString;
            }
            dg1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        dg1 dg1Var = this.a;
        ColorStateList linkTextColors = dg1Var.getLinkTextColors();
        q1c q1cVar = r1c.a;
        dg1Var.setTag(2131296711, null);
        r1c.G(dg1Var, this.c, this.s);
        if (linkTextColors != null) {
            dg1Var.setLinkTextColor(linkTextColors);
        }
        dg1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        k0c k0cVar = this.s;
        dg1 dg1Var = this.a;
        r1c.X(dg1Var, i, k0cVar);
        dg1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = p0c.u0(p0c.v6, this.s);
            dg1 dg1Var = this.a;
            if (dg1Var != null && u0 != this.w) {
                this.w = u0;
                dg1Var.setEmojiColor(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public wxb(Context context, k0c k0cVar) {
        this(24, k0cVar, context);
    }

    public wxb(Context context) {
        this(24, null, context);
    }
}
