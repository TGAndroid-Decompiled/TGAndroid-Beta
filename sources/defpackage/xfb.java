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
public final class xfb implements View.OnClickListener {
    public final byte a;
    public final nhb b;

    public xfb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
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
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhb nhbVar2 = this.b;
                if (nhbVar2.L1 != null && nhbVar2.E2 == null && nhbVar2.j1 != null) {
                    ValueAnimator valueAnimator = nhbVar2.G2;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        boolean z3 = nhbVar2.L1.y0;
                        Bitmap createBitmap = Bitmap.createBitmap(nhbVar2.n.getWidth(), nhbVar2.n.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        nhbVar2.j1.setAlpha(0.0f);
                        chb chbVar = nhbVar2.Y0;
                        if (chbVar != null) {
                            chbVar.h0 = true;
                        }
                        rgb rgbVar = nhbVar2.w1;
                        if (rgbVar != null) {
                            rgbVar.C0 = true;
                        }
                        nhbVar2.n.draw(canvas);
                        chb chbVar2 = nhbVar2.Y0;
                        if (chbVar2 != null) {
                            chbVar2.h0 = false;
                        }
                        rgb rgbVar2 = nhbVar2.w1;
                        if (rgbVar2 != null) {
                            rgbVar2.C0 = false;
                        }
                        nhbVar2.j1.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        nhbVar2.j1.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        xgb xgbVar = new xgb(nhbVar2, nhbVar2.b, z3, canvas, (nhbVar2.j1.getMeasuredWidth() / 2.0f) + f, (nhbVar2.j1.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n, paint, createBitmap, paint2, f, f2);
                        nhbVar2.E2 = xgbVar;
                        xgbVar.setOnTouchListener(new d12((byte) 27));
                        nhbVar2.F2 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        nhbVar2.G2 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(nhbVar2, (byte) 2));
                        nhbVar2.G2.addListener(new pgb(nhbVar2, (byte) 2));
                        nhbVar2.G2.setStartDelay(80L);
                        ValueAnimator valueAnimator2 = nhbVar2.G2;
                        if (z3) {
                            j = 320;
                        } else {
                            j = 450;
                        }
                        valueAnimator2.setDuration(j);
                        ValueAnimator valueAnimator3 = nhbVar2.G2;
                        if (z3) {
                            j63Var = j63.i;
                        } else {
                            j63Var = j63.h;
                        }
                        valueAnimator3.setInterpolator(j63Var);
                        nhbVar2.G2.start();
                        nhbVar2.n.addView(nhbVar2.E2, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new wfb(nhbVar2, (byte) 4));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nhbVar.l0(-1, false, true);
                return;
            case 2:
                nhbVar.l0(-1, false, true);
                return;
            case 3:
                if (!nhbVar.T1) {
                    nhbVar.L();
                    return;
                }
                return;
            case 4:
                vdb vdbVar = nhbVar.L1;
                if (vdbVar != null && !nhbVar.T1) {
                    vdbVar.Y = !vdbVar.Y;
                    ArrayList arrayList = vdbVar.T;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            ((vdb) obj).Y = nhbVar.L1.Y;
                        }
                    }
                    boolean isEmpty = TextUtils.isEmpty(nhbVar.L1.y);
                    vdb vdbVar2 = nhbVar.L1;
                    if (vdbVar2.o0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (nhbVar.h0 == -1) {
                        ek5 ek5Var = nhbVar.l1;
                        if (vdbVar2.Y) {
                            if (isEmpty && !z) {
                                i2 = 2131744100;
                            } else {
                                i2 = 2131744232;
                            }
                            M0 = of6.M0(i2, null);
                        } else {
                            if (isEmpty && !z) {
                                i = 2131744099;
                            } else {
                                i = 2131744231;
                            }
                            M0 = of6.M0(i, null);
                        }
                        boolean z4 = nhbVar.l1.W;
                        if (ek5Var.getMeasuredWidth() < 0) {
                            ek5Var.H = M0;
                        } else {
                            tn tnVar = ek5Var.I;
                            if (!of6.a0 && z4) {
                                z2 = true;
                            }
                            tnVar.t(M0, z2, true);
                        }
                        nhbVar.l1.w();
                    }
                    nhbVar.f0(nhbVar.L1.Y, true);
                    nhbVar.Y0.b();
                    return;
                }
                return;
            case 5:
                boolean j2 = nhbVar.Y0.j();
                nhbVar.Y0.x(-9982, j2);
                ((rk8) nhbVar.k1.c).a(!j2, true);
                return;
            case 6:
                if (nhbVar.C0 != null && !nhbVar.T1) {
                    String B = nhbVar.B();
                    String E = nhbVar.E();
                    if (B != null && !B.equals(E)) {
                        sgb sgbVar = nhbVar.C0;
                        if (sgbVar != null && sgbVar.getCameraSession() != null) {
                            if (nhbVar.C0.isFrontface() && !nhbVar.C0.getCameraSession().hasFlashModes()) {
                                int indexOf = nhbVar.v2.indexOf(E);
                                if (indexOf >= 0) {
                                    nhbVar.u2 = indexOf;
                                    yg7.e1().edit().putInt("frontflash", nhbVar.u2).apply();
                                }
                            } else {
                                nhbVar.C0.getCameraSession().setCurrentFlashMode(E);
                            }
                        }
                        nhbVar.e0(E);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                sgb sgbVar2 = nhbVar.C0;
                if (sgbVar2 != null && nhbVar.g0 == 0) {
                    sgbVar2.toggleDual();
                    nhbVar.G0.setValue(nhbVar.C0.isDual());
                    mzb mzbVar = nhbVar.G0;
                    if (nhbVar.C0.isDual()) {
                        i3 = 2131754882;
                    } else {
                        i3 = 2131754883;
                    }
                    mzbVar.setContentDescription(of6.M0(i3, null));
                    nhbVar.m1.f(true);
                    yg7.e1().edit().putInt("storydualhint", 2).apply();
                    if (nhbVar.n1.W) {
                        yg7.e1().edit().putInt("storysvddualhint", 2).apply();
                    }
                    nhbVar.n1.f(true);
                    return;
                }
                return;
            case 8:
                if (nhbVar.g0 == 0 && !nhbVar.b2) {
                    sgb sgbVar3 = nhbVar.C0;
                    if (sgbVar3 != null && sgbVar3.isDual()) {
                        nhbVar.C0.toggleDual();
                    }
                    if (!nhbVar.J0.e && !nhbVar.B0.i()) {
                        nhbVar.B0.o(nhbVar.A0);
                        nhbVar.J0.setSelected(nhbVar.A0);
                        nhbVar.H0.a(new sm2(nhbVar.A0, false), true);
                        nhbVar.H0.setSelected(true);
                        sgb sgbVar4 = nhbVar.C0;
                        if (sgbVar4 != null) {
                            sgbVar4.recordHevc = !nhbVar.B0.i();
                        }
                        zw4 zw4Var = nhbVar.N0;
                        if (zw4Var != null) {
                            zw4Var.setMultipleOnClick(nhbVar.B0.i());
                            nhbVar.N0.setMaxCount(Math.min(10, rm2.b() - nhbVar.B0.getFilledCount()));
                        }
                    }
                    nhbVar.J0.a(!vm2Var.e, true);
                    nhbVar.m0(true);
                    return;
                }
                return;
            case 9:
                nhbVar.B0.o(null);
                nhbVar.B0.b();
                nhbVar.J0.setSelected((rm2) null);
                sgb sgbVar5 = nhbVar.C0;
                if (sgbVar5 != null) {
                    sgbVar5.recordHevc = !nhbVar.B0.i();
                }
                nhbVar.J0.a(false, true);
                nhbVar.m0(true);
                zw4 zw4Var2 = nhbVar.N0;
                if (zw4Var2 != null) {
                    zw4Var2.setMultipleOnClick(nhbVar.B0.i());
                    nhbVar.N0.setMaxCount(Math.min(10, rm2.b() - nhbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                nhbVar.k0();
                return;
            case 11:
                sgb sgbVar6 = nhbVar.C0;
                if (sgbVar6 != null && !nhbVar.T1 && !nhbVar.Q1 && sgbVar6.isInited() && nhbVar.g0 == 0) {
                    nhbVar.C0.switchCamera();
                    nhbVar.P0.d(180.0f);
                    yg7.e1().edit().putBoolean("stories_camera", nhbVar.C0.isFrontface()).apply();
                    boolean q0 = nhbVar.q0();
                    in4 in4Var = nhbVar.s;
                    if (q0) {
                        in4Var.c(null);
                        return;
                    } else {
                        in4Var.d();
                        return;
                    }
                }
                return;
            case 12:
                nhbVar.k0();
                return;
            case 13:
                vdb vdbVar3 = nhbVar.L1;
                if (vdbVar3 != null) {
                    vdbVar3.f0 = true;
                    vdbVar3.e0 = nhbVar.N1;
                    nhbVar.X();
                    vdb vdbVar4 = nhbVar.L1;
                    if (vdbVar4 != null && !vdbVar4.b0) {
                        ol.e3(new wfb(nhbVar, (byte) 29), 400L);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (nhbVar.t2) {
                    nhbVar.a0(true);
                    return;
                }
                return;
        }
    }
}
