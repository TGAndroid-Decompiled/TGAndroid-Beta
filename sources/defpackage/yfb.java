package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yfb implements View.OnClickListener {
    public final byte a;
    public final ohb b;

    public yfb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        j63 j63Var;
        boolean z;
        int i;
        String M0;
        int i2;
        int i3;
        vm2 vm2Var;
        byte b = this.a;
        boolean z2 = false;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar2 = this.b;
                if (ohbVar2.L1 != null && ohbVar2.E2 == null && ohbVar2.j1 != null) {
                    ValueAnimator valueAnimator = ohbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z3 = ohbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(ohbVar2.n.getWidth(), ohbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ohbVar2.j1.setAlpha(0.0f);
                        dhb dhbVar = ohbVar2.Y0;
                        if (dhbVar != null) {
                            dhbVar.h0 = true;
                        }
                        sgb sgbVar = ohbVar2.w1;
                        if (sgbVar != null) {
                            sgbVar.C0 = true;
                        }
                        ohbVar2.n.draw(canvas);
                        dhb dhbVar2 = ohbVar2.Y0;
                        if (dhbVar2 != null) {
                            dhbVar2.h0 = false;
                        }
                        sgb sgbVar2 = ohbVar2.w1;
                        if (sgbVar2 != null) {
                            sgbVar2.C0 = false;
                        }
                        ohbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ohbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ygb ygbVar = new ygb(ohbVar2, ohbVar2.b, z3, canvas, (ohbVar2.j1.getMeasuredWidth() / 2.0f) + f, (ohbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n, paint, createBitmap, paint2, f, f2);
                        ohbVar2.E2 = ygbVar;
                        ygbVar.setOnTouchListener(new d12((byte) 27));
                        ohbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ohbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(ohbVar2, (byte) 2));
                        ohbVar2.G2.addListener(new qgb(ohbVar2, (byte) 2));
                        ohbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = ohbVar2.G2;
                        if (z3) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = ohbVar2.G2;
                        if (z3) {
                            j63Var = j63.i;
                        } else {
                            j63Var = j63.h;
                        }
                        valueAnimator3.setInterpolator(j63Var);
                        ohbVar2.G2.start();
                        ohbVar2.n.addView(ohbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new xfb(ohbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ohbVar.l0(-1, false, true);
                return;
            case 2:
                ohbVar.l0(-1, false, true);
                return;
            case 3:
                if (!ohbVar.T1) {
                    ohbVar.L();
                    return;
                }
                return;
            case 4:
                wdb wdbVar = ohbVar.L1;
                if (wdbVar != null && !ohbVar.T1) {
                    wdbVar.Y = !wdbVar.Y;
                    ArrayList arrayList = wdbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((wdb) obj).Y = ohbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(ohbVar.L1.y);
                    wdb wdbVar2 = ohbVar.L1;
                    if (wdbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ohbVar.h0 == -1) {
                        fk5 fk5Var = ohbVar.l1;
                        if (wdbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744100;
                            } else {
                                i2 = 2131744232;
                            }
                            M0 = pf6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744099;
                            } else {
                                i = 2131744231;
                            }
                            M0 = pf6.M0(i, null);
                        }
                        boolean z4 = ohbVar.l1.W;
                        if (fk5Var.getMeasuredWidth() < 0) {
                            fk5Var.H = M0;
                        } else {
                            tn tnVar = fk5Var.I;
                            if (!pf6.a0 && z4) {
                                z2 = true;
                            }
                            tnVar.t(M0, z2, true);
                        }
                        ohbVar.l1.w();
                    }
                    ohbVar.f0(ohbVar.L1.Y, true);
                    ohbVar.Y0.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = ohbVar.Y0.j();
                ohbVar.Y0.x(-9982, j2);
                ((sk8) ohbVar.k1.c).a(!j2, true);
                return;
            case 6:
                if (ohbVar.C0 != null && !ohbVar.T1) {
                    String B = ohbVar.B();
                    String E = ohbVar.E();
                    if (B != null && !B.equals(E)) {
                        tgb tgbVar = ohbVar.C0;
                        if (tgbVar != null && tgbVar.getCameraSession() != null) {
                            if (ohbVar.C0.isFrontface() && !ohbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = ohbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    ohbVar.u2 = indexOf;
                                    zg7.e1().edit().putInt("frontflash", ohbVar.u2).apply();
                                }
                            } else {
                                ohbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        ohbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                tgb tgbVar2 = ohbVar.C0;
                if (tgbVar2 != null && ohbVar.g0 == 0) {
                    tgbVar2.toggleDual();
                    ohbVar.G0.setValue(ohbVar.C0.isDual());
                    nzb nzbVar = ohbVar.G0;
                    if (ohbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    nzbVar.setContentDescription(pf6.M0(i3, null));
                    ohbVar.m1.f(true);
                    zg7.e1().edit().putInt("storydualhint", 2).apply();
                    if (ohbVar.n1.W) {
                        zg7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    ohbVar.n1.f(true);
                    return;
                }
                return;
            case 8:
                if (ohbVar.g0 == 0 && !ohbVar.b2) {
                    tgb tgbVar3 = ohbVar.C0;
                    if (tgbVar3 != null && tgbVar3.isDual()) {
                        ohbVar.C0.toggleDual();
                    }
                    if (!ohbVar.J0.e && !ohbVar.B0.i()) {
                        ohbVar.B0.o(ohbVar.A0);
                        ohbVar.J0.setSelected(ohbVar.A0);
                        ohbVar.H0.a(new sm2(ohbVar.A0, false), true);
                        ohbVar.H0.setSelected(true);
                        tgb tgbVar4 = ohbVar.C0;
                        if (tgbVar4 != null) {
                            tgbVar4.recordHevc = !ohbVar.B0.i();
                        }
                        ax4 ax4Var = ohbVar.N0;
                        if (ax4Var != null) {
                            ax4Var.setMultipleOnClick(ohbVar.B0.i());
                            ohbVar.N0.setMaxCount(Math.min(10, rm2.b() - ohbVar.B0.getFilledCount()));
                        }
                    }
                    ohbVar.J0.a(!vm2Var.e, true);
                    ohbVar.m0(true);
                    return;
                }
                return;
            case 9:
                ohbVar.B0.o(null);
                ohbVar.B0.b();
                ohbVar.J0.setSelected((rm2) null);
                tgb tgbVar5 = ohbVar.C0;
                if (tgbVar5 != null) {
                    tgbVar5.recordHevc = !ohbVar.B0.i();
                }
                ohbVar.J0.a(false, true);
                ohbVar.m0(true);
                ax4 ax4Var2 = ohbVar.N0;
                if (ax4Var2 != null) {
                    ax4Var2.setMultipleOnClick(ohbVar.B0.i());
                    ohbVar.N0.setMaxCount(Math.min(10, rm2.b() - ohbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                ohbVar.k0();
                return;
            case 11:
                tgb tgbVar6 = ohbVar.C0;
                if (tgbVar6 != null && !ohbVar.T1 && !ohbVar.Q1 && tgbVar6.isInited() && ohbVar.g0 == 0) {
                    ohbVar.C0.switchCamera();
                    ohbVar.P0.d(180.0f);
                    zg7.e1().edit().putBoolean("stories_camera", ohbVar.C0.isFrontface()).apply();
                    boolean q0 = ohbVar.q0();
                    jn4 jn4Var = ohbVar.s;
                    if (q0) {
                        jn4Var.c(null);
                        return;
                    } else {
                        jn4Var.d();
                        return;
                    }
                }
                return;
            case 12:
                ohbVar.k0();
                return;
            case 13:
                wdb wdbVar3 = ohbVar.L1;
                if (wdbVar3 != null) {
                    wdbVar3.f0 = true;
                    wdbVar3.e0 = ohbVar.N1;
                    ohbVar.X();
                    wdb wdbVar4 = ohbVar.L1;
                    if (wdbVar4 != null && !wdbVar4.b0) {
                        ol.e3(new xfb(ohbVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (ohbVar.t2) {
                    ohbVar.a0(true);
                    return;
                }
                return;
        }
    }
}
