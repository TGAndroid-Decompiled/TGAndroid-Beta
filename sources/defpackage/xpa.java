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
public final class xpa extends FrameLayout implements tqb {
    public final wqb a;
    public final jo b;
    public final jo c;
    public final jo d;
    public final b01 e;
    public int f;
    public int h;
    public rfc n;
    public wpa r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public xpa(Context context, wqb wqbVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = wqbVar;
        jo joVar = new jo(context, true, true, true);
        this.b = joVar;
        r53 r53Var = r53.h;
        joVar.b(0.3f, 220L, r53Var);
        joVar.setTextSize(hm.L(13.0f));
        int i = brb.y6;
        asb.U(joVar, i, wqbVar);
        joVar.setGravity(3);
        joVar.setEmojiCacheType(19);
        joVar.setEmojiColor(-1);
        joVar.setImportantForAccessibility(2);
        addView(joVar, dve.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        jo joVar2 = new jo(context, false, true, true);
        this.c = joVar2;
        joVar2.b(0.3f, 220L, r53Var);
        joVar2.setTextSize(hm.L(13.0f));
        joVar2.setGravity(17);
        asb.U(joVar2, brb.I6, wqbVar);
        joVar2.setEmojiColor(-1);
        joVar2.setEmojiCacheType(19);
        joVar2.setImportantForAccessibility(2);
        addView(joVar2, dve.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        jo joVar3 = new jo(context, true, true, true);
        this.d = joVar3;
        joVar3.b(0.3f, 220L, r53Var);
        joVar3.setTextSize(hm.L(13.0f));
        joVar3.setGravity(5);
        joVar3.setTextColor(brb.v0(i, wqbVar));
        joVar3.setEmojiColor(-1);
        joVar3.setEmojiCacheType(19);
        joVar3.setImportantForAccessibility(2);
        addView(joVar3, dve.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        b01 b01Var = new b01(context, false, wqbVar, (byte) 2);
        this.e = b01Var;
        b01Var.setReportChanges(true);
        b01Var.setDelegate(new ha9(this, (byte) 12));
        addView(b01Var, dve.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        wpa wpaVar = this.r;
        if (wpaVar.c != null) {
            int i3 = 1;
            while (true) {
                wpa wpaVar2 = this.r;
                int[] iArr = wpaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * wpaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    wpaVar = wpaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - wpaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, wpa wpaVar, rfc rfcVar) {
        this.f = i;
        this.r = wpaVar;
        this.n = rfcVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        wpa wpaVar = this.r;
        if (wpaVar != null && wpaVar.e != null) {
            jo joVar = this.b;
            joVar.a();
            jo joVar2 = this.d;
            joVar2.a();
            jo joVar3 = this.c;
            joVar3.a();
            joVar3.c((CharSequence) this.r.e.i(0, Integer.valueOf(i)), z, true);
            joVar.c((CharSequence) this.r.e.i(-1, Integer.valueOf(this.r.b())), z, true);
            joVar2.c((CharSequence) this.r.e.i(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = brb.I6;
            } else {
                i2 = brb.y6;
            }
            joVar2.c.v(brb.v0(i2, this.a), z);
            joVar2.invalidate();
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
                    ofFloat.addUpdateListener(new pia(this, (byte) 3));
                    this.y.addListener(new t7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (brb.I.o()) {
                    hm.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                joVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, hm.L(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - hm.L(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        jo joVar;
        int i;
        try {
            wpa wpaVar = this.r;
            if (wpaVar != null && (joVar = this.d) != null) {
                if (this.f >= wpaVar.a()) {
                    i = brb.I6;
                } else {
                    i = brb.y6;
                }
                joVar.c.v(brb.v0(i, this.a), false);
                joVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
