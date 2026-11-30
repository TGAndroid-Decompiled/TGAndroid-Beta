package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class wqa extends FrameLayout implements qrb {
    public final trb a;
    public final in b;
    public final in c;
    public final in d;
    public final cz0 e;
    public int f;
    public int h;
    public ngc n;
    public vqa r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public wqa(Context context, trb trbVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = trbVar;
        in inVar = new in(context, true, true, true);
        this.b = inVar;
        v43 v43Var = v43.h;
        inVar.b(0.3f, 220L, v43Var);
        inVar.setTextSize(hl.M(13.0f));
        int i = xrb.y6;
        vsb.U(inVar, i, trbVar);
        inVar.setGravity(3);
        inVar.setEmojiCacheType(19);
        inVar.setEmojiColor(-1);
        inVar.setImportantForAccessibility(2);
        addView(inVar, rwe.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        in inVar2 = new in(context, false, true, true);
        this.c = inVar2;
        inVar2.b(0.3f, 220L, v43Var);
        inVar2.setTextSize(hl.M(13.0f));
        inVar2.setGravity(17);
        vsb.U(inVar2, xrb.I6, trbVar);
        inVar2.setEmojiColor(-1);
        inVar2.setEmojiCacheType(19);
        inVar2.setImportantForAccessibility(2);
        addView(inVar2, rwe.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        in inVar3 = new in(context, true, true, true);
        this.d = inVar3;
        inVar3.b(0.3f, 220L, v43Var);
        inVar3.setTextSize(hl.M(13.0f));
        inVar3.setGravity(5);
        inVar3.setTextColor(xrb.v0(i, trbVar));
        inVar3.setEmojiColor(-1);
        inVar3.setEmojiCacheType(19);
        inVar3.setImportantForAccessibility(2);
        addView(inVar3, rwe.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        cz0 cz0Var = new cz0(context, false, trbVar, (byte) 2);
        this.e = cz0Var;
        cz0Var.setReportChanges(true);
        cz0Var.setDelegate(new eb9(this, (byte) 12));
        addView(cz0Var, rwe.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
    }

    public static int[] a(int[] iArr, int i) {
        boolean z = false;
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 <= i) {
                i2++;
                if (i3 == i) {
                    z = true;
                }
            }
        }
        if (!z) {
            i2++;
        }
        if (i2 == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i2];
        int i4 = 0;
        for (int i5 : iArr) {
            if (i5 <= i) {
                iArr2[i4] = i5;
                i4++;
            }
        }
        if (!z) {
            iArr2[i4] = i;
        }
        return iArr2;
    }

    public final float b(int i) {
        int i2;
        vqa vqaVar = this.r;
        if (vqaVar.c != null) {
            int i3 = 1;
            while (true) {
                vqa vqaVar2 = this.r;
                int[] iArr = vqaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * vqaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    vqaVar = vqaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - vqaVar.b()) / (this.r.a() - this.r.b()));
    }

    public final int c(int i) {
        if (this.r.c != null) {
            int i2 = 1;
            while (true) {
                int[] iArr = this.r.c;
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = i2 - 1;
                int i4 = iArr[i3];
                int i5 = iArr[i2];
                if (i >= i4 && i <= i5) {
                    return i3;
                }
                i2++;
            }
        }
        return i;
    }

    public final void d(int i, vqa vqaVar, ngc ngcVar) {
        this.f = i;
        this.r = vqaVar;
        this.n = ngcVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        vqa vqaVar = this.r;
        if (vqaVar != null && vqaVar.e != null) {
            in inVar = this.b;
            inVar.a();
            in inVar2 = this.d;
            inVar2.a();
            in inVar3 = this.c;
            inVar3.a();
            inVar3.c((CharSequence) this.r.e.g(0, Integer.valueOf(i)), z, true);
            inVar.c((CharSequence) this.r.e.g(-1, Integer.valueOf(this.r.b())), z, true);
            inVar2.c((CharSequence) this.r.e.g(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = xrb.I6;
            } else {
                i2 = xrb.y6;
            }
            inVar2.c.v(xrb.v0(i2, this.a), z);
            inVar2.invalidate();
            if (i >= this.r.a()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (Math.abs(this.x - f) >= 0.01f) {
                ValueAnimator valueAnimator = this.y;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.y = null;
                }
                this.x = f;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, f);
                    this.y = ofFloat;
                    ofFloat.addUpdateListener(new opa(this, (byte) 1));
                    this.y.addListener(new t7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (xrb.I.o()) {
                    hl.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                inVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, hl.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - hl.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
        }
    }

    public void setLabel(CharSequence charSequence) {
        this.s = charSequence;
    }

    public void setMinValueAllowed(int i) {
        this.h = i;
        if (this.f < i) {
            this.f = i;
        }
        if (this.r == null) {
            return;
        }
        this.e.setMinProgress(b(i));
        e(this.f, false);
        invalidate();
    }

    @Override
    public final void updateColors() {
        in inVar;
        int i;
        try {
            vqa vqaVar = this.r;
            if (vqaVar != null && (inVar = this.d) != null) {
                if (this.f >= vqaVar.a()) {
                    i = xrb.I6;
                } else {
                    i = xrb.y6;
                }
                inVar.c.v(xrb.v0(i, this.a), false);
                inVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
