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
public final class zwa extends FrameLayout implements rle {
    public final ule a;
    public final vo b;
    public final vo c;
    public final vo d;
    public final t01 e;
    public int f;
    public int h;
    public ubf n;
    public ywa r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public zwa(Context context, ule uleVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = uleVar;
        vo voVar = new vo(context, true, true, true);
        this.b = voVar;
        i63 i63Var = i63.h;
        voVar.b(0.3f, 220L, i63Var);
        voVar.setTextSize(nm.M(13.0f));
        int i = yle.s6;
        ane.U(voVar, i, uleVar);
        voVar.setGravity(3);
        voVar.setEmojiCacheType(19);
        voVar.setEmojiColor(-1);
        voVar.setImportantForAccessibility(2);
        addView(voVar, euh.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vo voVar2 = new vo(context, false, true, true);
        this.c = voVar2;
        voVar2.b(0.3f, 220L, i63Var);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setGravity(17);
        ane.U(voVar2, yle.C6, uleVar);
        voVar2.setEmojiColor(-1);
        voVar2.setEmojiCacheType(19);
        voVar2.setImportantForAccessibility(2);
        addView(voVar2, euh.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vo voVar3 = new vo(context, true, true, true);
        this.d = voVar3;
        voVar3.b(0.3f, 220L, i63Var);
        voVar3.setTextSize(nm.M(13.0f));
        voVar3.setGravity(5);
        voVar3.setTextColor(yle.u0(i, uleVar));
        voVar3.setEmojiColor(-1);
        voVar3.setEmojiCacheType(19);
        voVar3.setImportantForAccessibility(2);
        addView(voVar3, euh.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        t01 t01Var = new t01(context, false, uleVar, (byte) 2);
        this.e = t01Var;
        t01Var.setReportChanges(true);
        t01Var.setDelegate(new xa8(this, (byte) 26));
        addView(t01Var, euh.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        ywa ywaVar = this.r;
        if (ywaVar.c != null) {
            int i3 = 1;
            while (true) {
                ywa ywaVar2 = this.r;
                int[] iArr = ywaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * ywaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    ywaVar = ywaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - ywaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, ywa ywaVar, ubf ubfVar) {
        this.f = i;
        this.r = ywaVar;
        this.n = ubfVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        ywa ywaVar = this.r;
        if (ywaVar != null && ywaVar.e != null) {
            vo voVar = this.b;
            voVar.a();
            vo voVar2 = this.d;
            voVar2.a();
            vo voVar3 = this.c;
            voVar3.a();
            voVar3.c((CharSequence) this.r.e.h(0, Integer.valueOf(i)), z, true);
            voVar.c((CharSequence) this.r.e.h(-1, Integer.valueOf(this.r.b())), z, true);
            voVar2.c((CharSequence) this.r.e.h(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = yle.C6;
            } else {
                i2 = yle.s6;
            }
            voVar2.c.v(yle.u0(i2, this.a), z);
            voVar2.invalidate();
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
                    ofFloat.addUpdateListener(new f8a(this, (byte) 15));
                    this.y.addListener(new t7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (yle.I.o()) {
                    nm.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                voVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, nm.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - nm.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        vo voVar;
        int i;
        try {
            ywa ywaVar = this.r;
            if (ywaVar != null && (voVar = this.d) != null) {
                if (this.f >= ywaVar.a()) {
                    i = yle.C6;
                } else {
                    i = yle.s6;
                }
                voVar.c.v(yle.u0(i, this.a), false);
                voVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
