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
public class xod extends FrameLayout implements hrd {
    public final sh1 a;
    public final mj6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final krd s;
    public int w;

    public xod(int i, krd krdVar, Context context) {
        super(context);
        int i2;
        this.c = ord.D6;
        this.e = 10;
        this.f = 17;
        this.s = krdVar;
        mj6 mj6Var = new mj6(this);
        this.b = mj6Var;
        sh1 sh1Var = new sh1(this, context, mj6Var, krdVar);
        this.a = sh1Var;
        sh1Var.setTextSize(1, 14.0f);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        sh1Var.setGravity(i2);
        sh1Var.setPadding(0, an.M(10.0f), 0, an.M(17.0f));
        sh1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = ord.v6;
        qsd.X(sh1Var, i3, krdVar);
        int u0 = ord.u0(i3, krdVar);
        this.w = u0;
        sh1Var.setEmojiColor(u0);
        qsd.G(sh1Var, this.c, krdVar);
        sh1Var.setImportantForAccessibility(2);
        float f = i;
        addView(sh1Var, tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = qo6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        sh1 sh1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(sh1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        sh1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public pj6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mj6 mj6Var = this.b;
        if (mj6Var != null) {
            canvas.save();
            sh1 sh1Var = this.a;
            canvas.translate(sh1Var.getLeft(), sh1Var.getTop());
            if (mj6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(this.h), 1073741824));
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
            sh1 sh1Var = this.a;
            if (charSequence == null) {
                sh1Var.setPadding(0, an.M(2.0f), 0, 0);
            } else {
                sh1Var.setPadding(0, an.M(this.e), 0, an.M(this.f));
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
            sh1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        sh1 sh1Var = this.a;
        ColorStateList linkTextColors = sh1Var.getLinkTextColors();
        psd psdVar = qsd.a;
        sh1Var.setTag(2131296711, null);
        qsd.G(sh1Var, this.c, this.s);
        if (linkTextColors != null) {
            sh1Var.setLinkTextColor(linkTextColors);
        }
        sh1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        krd krdVar = this.s;
        sh1 sh1Var = this.a;
        qsd.X(sh1Var, i, krdVar);
        sh1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = ord.u0(ord.v6, this.s);
            sh1 sh1Var = this.a;
            if (sh1Var != null && u0 != this.w) {
                this.w = u0;
                sh1Var.setEmojiColor(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public xod(Context context, krd krdVar) {
        this(24, krdVar, context);
    }

    public xod(Context context) {
        this(24, null, context);
    }
}
