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
public class wtb extends FrameLayout implements fwb {
    public final eg1 a;
    public final fc6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final iwb s;
    public int w;

    public wtb(int i, iwb iwbVar, Context context) {
        super(context);
        int i2;
        this.c = nwb.J6;
        this.e = 10;
        this.f = 17;
        this.s = iwbVar;
        fc6 fc6Var = new fc6(this);
        this.b = fc6Var;
        eg1 eg1Var = new eg1(this, context, fc6Var, iwbVar);
        this.a = eg1Var;
        eg1Var.setTextSize(1, 14.0f);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        eg1Var.setGravity(i2);
        eg1Var.setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
        eg1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i3 = nwb.B6;
        lxb.X(eg1Var, i3, iwbVar);
        int w0 = nwb.w0(i3, iwbVar);
        this.w = w0;
        eg1Var.setEmojiColor(w0);
        lxb.G(eg1Var, this.c, iwbVar);
        eg1Var.setImportantForAccessibility(2);
        float f = i;
        addView(eg1Var, k1f.d(-1, -2.0f, (kh6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = kh6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        float f = 0.5f;
        eg1 eg1Var = this.a;
        if (arrayList != null) {
            if (z) {
                f = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(eg1Var, View.ALPHA, f));
            return;
        }
        if (z) {
            f = 1.0f;
        }
        eg1Var.setAlpha(f);
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public ic6 getTextView() {
        return this.a;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fc6 fc6Var = this.b;
        if (fc6Var != null) {
            canvas.save();
            eg1 eg1Var = this.a;
            canvas.translate(eg1Var.getLeft(), eg1Var.getTop());
            if (fc6Var.g(canvas)) {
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
    public final void onMeasure(int i, int i2) {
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
            eg1 eg1Var = this.a;
            if (charSequence == null) {
                eg1Var.setPadding(0, bm.M(2.0f), 0, 0);
            } else {
                eg1Var.setPadding(0, bm.M(this.e), 0, bm.M(this.f));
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
            eg1Var.setText(charSequence);
        }
    }

    public void setTextColor(int i) {
        eg1 eg1Var = this.a;
        ColorStateList linkTextColors = eg1Var.getLinkTextColors();
        kxb kxbVar = lxb.a;
        eg1Var.setTag(2131296711, null);
        lxb.G(eg1Var, this.c, this.s);
        if (linkTextColors != null) {
            eg1Var.setLinkTextColor(linkTextColors);
        }
        eg1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        iwb iwbVar = this.s;
        eg1 eg1Var = this.a;
        lxb.X(eg1Var, i, iwbVar);
        eg1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int w0 = nwb.w0(nwb.B6, this.s);
            eg1 eg1Var = this.a;
            if (eg1Var != null && w0 != this.w) {
                this.w = w0;
                eg1Var.setEmojiColor(w0);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public void a() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public wtb(Context context, iwb iwbVar) {
        this(24, iwbVar, context);
    }

    public wtb(Context context) {
        this(24, null, context);
    }
}
