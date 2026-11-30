package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class zb8 implements View.OnClickListener {
    public final byte a;
    public final PhotoViewer b;

    public zb8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        bic bicVar;
        int i3;
        Bitmap bitmap;
        Bitmap bitmap2;
        se8 se8Var;
        g41 g41Var;
        y57 y57Var;
        i87 b;
        ef8 ef8Var;
        float f = 1.0f;
        boolean z = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.e();
                photoViewer.o2(0);
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.d9;
                if (photoViewer2.J1.a()) {
                    Activity activity = photoViewer2.E;
                    if (activity != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer2.w2, activity);
                        alertDialog$Builder.a.U = sc6.M0(2131751362, "DiscardChanges");
                        alertDialog$Builder.a.S = sc6.M0(2131689472, "AppName");
                        alertDialog$Builder.j(sc6.M0(2131747550, "OK"), new fc8(photoViewer2));
                        alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
                        photoViewer2.b2(alertDialog$Builder);
                        return;
                    }
                    return;
                }
                photoViewer2.o2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.d9;
                photoViewer3.d8 = photoViewer3.f8;
                photoViewer3.N();
                photoViewer3.h2(false);
                photoViewer3.x1(2);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.d9;
                Object obj = photoViewer4.f7.get(photoViewer4.O4);
                if (obj instanceof kp6) {
                    ((kp6) obj).s = photoViewer4.k0();
                }
                photoViewer4.h2(false);
                photoViewer4.x1(2);
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.d9;
                y57 y57Var2 = photoViewer5.S4;
                if (y57Var2 != null && y57Var2.q4()) {
                    e eVar = photoViewer5.l4;
                    if (eVar instanceof cv1) {
                        ((cv1) eVar).Y9(photoViewer5.S4, false, true);
                    }
                    photoViewer5.A(true, false);
                    String str = photoViewer5.S4.T0;
                    if (str != null) {
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = photoViewer5.F;
                        }
                        n01.t(context, Uri.parse(str), true, false, false, null, null, false, ce7.s1(photoViewer5.U).l4.I2.f, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.d9;
                photoViewer6.u5.m(false, true);
                photoViewer6.v5.m(false, true);
                photoViewer6.o2(0);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.d9;
                photoViewer7.u5.m(false, true);
                photoViewer7.v5.m(false, true);
                photoViewer7.e();
                photoViewer7.o2(0);
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.d9;
                photoViewer8.F1(false, 0, 0, false, false, false);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.d9;
                photoViewer9.o2(5);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.d9;
                photoViewer10.z();
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.d9;
                if (!photoViewer11.p5.b.R && (i = photoViewer11.O4) >= 0 && i < photoViewer11.f7.size() && (photoViewer11.f7.get(photoViewer11.O4) instanceof rp6)) {
                    rp6 rp6Var = (rp6) photoViewer11.f7.get(photoViewer11.O4);
                    long time = photoViewer11.p5.getTime();
                    String x0 = PhotoViewer.x0();
                    photoViewer11.p5.b.setLoading(true);
                    Utilities.e.c(new jb7(photoViewer11, x0, rp6Var, time, (byte) 28));
                    return;
                }
                return;
            case 11:
                final PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.d9;
                if (!photoViewer12.K0()) {
                    photoViewer12.r = !photoViewer12.r;
                    ArrayList arrayList = photoViewer12.i1;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            ((jh5) obj2).f(true);
                        }
                    }
                    if (photoViewer12.r) {
                        final jh5 jh5Var = new jh5(photoViewer12.E, 3);
                        jh5Var.q(true);
                        jh5Var.u(sc6.M0(2131751166, null));
                        jh5Var.h = jh5.a(jh5Var.getText(), jh5Var.getTextPaint());
                        jh5Var.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
                        jh5Var.o(0.0f, 22.0f);
                        jh5Var.r0 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                jh5 jh5Var2 = jh5Var;
                                PhotoViewer photoViewer13 = photoViewer12;
                                switch (b2) {
                                    case 0:
                                        Drawable[] drawableArr13 = PhotoViewer.d9;
                                        ArrayList arrayList2 = photoViewer13.i1;
                                        if (arrayList2 != null) {
                                            arrayList2.remove(jh5Var2);
                                            return;
                                        }
                                        return;
                                    default:
                                        Drawable[] drawableArr14 = PhotoViewer.d9;
                                        ArrayList arrayList3 = photoViewer13.i1;
                                        if (arrayList3 != null) {
                                            arrayList3.remove(jh5Var2);
                                        }
                                        ArrayList arrayList4 = photoViewer13.j1;
                                        if (arrayList4 != null) {
                                            arrayList4.remove(jh5Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        };
                        if (photoViewer12.i1 == null) {
                            photoViewer12.i1 = new ArrayList();
                        }
                        photoViewer12.f0.addView(jh5Var, que.e(-1, 200, 83));
                        photoViewer12.i1.add(jh5Var);
                        jh5Var.w();
                    }
                    photoViewer12.J2();
                    photoViewer12.P2();
                    if (photoViewer12.r) {
                        CheckBox checkBox = photoViewer12.O0;
                        if (!checkBox.y) {
                            checkBox.callOnClick();
                            return;
                        }
                    }
                    Object obj3 = photoViewer12.f7.get(photoViewer12.O4);
                    if (obj3 instanceof kp6) {
                        ((kp6) obj3).s = photoViewer12.k0();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                final PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.d9;
                boolean U0 = photoViewer13.U0();
                boolean z2 = !U0;
                int i5 = photoViewer13.O4;
                if (i5 >= 0 && i5 < photoViewer13.f7.size()) {
                    Object obj4 = photoViewer13.f7.get(photoViewer13.O4);
                    if (obj4 instanceof rp6) {
                        ((rp6) obj4).O = Boolean.valueOf(z2);
                        SharedPreferences.Editor edit = a.b.getSharedPreferences("mainconfig", 0).edit();
                        kha.e1 = U0;
                        edit.putBoolean("photoLiveDefault", U0).apply();
                        ef8 ef8Var2 = photoViewer13.d;
                        if (ef8Var2 != null) {
                            ef8Var2.m();
                        }
                    }
                }
                photoViewer13.g1.a(!photoViewer13.U0(), true);
                ViewPropertyAnimator animate = photoViewer13.X7.animate();
                if (photoViewer13.U0()) {
                    f = 0.45f;
                }
                animate.alpha(f).start();
                if (photoViewer13.U0() && (bicVar = photoViewer13.G2) != null) {
                    bicVar.f0();
                }
                photoViewer13.f0.invalidate();
                if (photoViewer13.i1 == null) {
                    photoViewer13.i1 = new ArrayList();
                }
                if (photoViewer13.j1 == null) {
                    photoViewer13.j1 = new ArrayList();
                }
                ArrayList arrayList2 = photoViewer13.i1;
                int size2 = arrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj5 = arrayList2.get(i6);
                    i6++;
                    ((jh5) obj5).f(true);
                }
                final jh5 jh5Var2 = new jh5(photoViewer13.E, 3);
                if (photoViewer13.U0()) {
                    i2 = 2131748582;
                } else {
                    i2 = 2131748581;
                }
                jh5Var2.u(gl.T2(sc6.M0(i2, null)));
                jh5Var2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(6.0f));
                jh5Var2.o(0.0f, 28.0f);
                jh5Var2.r0 = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        jh5 jh5Var22 = jh5Var2;
                        PhotoViewer photoViewer132 = photoViewer13;
                        switch (b2) {
                            case 0:
                                Drawable[] drawableArr132 = PhotoViewer.d9;
                                ArrayList arrayList22 = photoViewer132.i1;
                                if (arrayList22 != null) {
                                    arrayList22.remove(jh5Var22);
                                    return;
                                }
                                return;
                            default:
                                Drawable[] drawableArr14 = PhotoViewer.d9;
                                ArrayList arrayList3 = photoViewer132.i1;
                                if (arrayList3 != null) {
                                    arrayList3.remove(jh5Var22);
                                }
                                ArrayList arrayList4 = photoViewer132.j1;
                                if (arrayList4 != null) {
                                    arrayList4.remove(jh5Var22);
                                    return;
                                }
                                return;
                        }
                    }
                };
                photoViewer13.f0.addView(jh5Var2, que.e(-1, 200, 83));
                photoViewer13.i1.add(jh5Var2);
                photoViewer13.j1.add(jh5Var2);
                jh5Var2.w();
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.d9;
                if (photoViewer14.d != null && !photoViewer14.K0()) {
                    photoViewer14.d.n();
                    photoViewer14.A(true, false);
                    return;
                }
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.d9;
                if (photoViewer15.d != null && !photoViewer15.K0()) {
                    photoViewer15.d.n();
                    photoViewer15.A(true, false);
                    return;
                }
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.d9;
                ArrayList arrayList3 = photoViewer16.f7;
                if (!photoViewer16.A7) {
                    se8 se8Var2 = photoViewer16.s5;
                    if (!se8Var2.R && se8Var2.o0 != 1 && (i3 = photoViewer16.O4) >= 0 && i3 < arrayList3.size() && !photoViewer16.o5.W) {
                        kp6 kp6Var = (kp6) arrayList3.get(photoViewer16.O4);
                        boolean isEmpty = TextUtils.isEmpty(kp6Var.i);
                        boolean z3 = !isEmpty;
                        se8 se8Var3 = photoViewer16.s5;
                        byte b2 = se8Var3.o0;
                        if (b2 == 0) {
                            se8Var3.setCancelState(true);
                            a6b a6bVar = photoViewer16.o5;
                            k52 k52Var = new k52(photoViewer16, z3, kp6Var, (byte) 3);
                            a6bVar.getClass();
                            a6bVar.setOnClickListener(new sz8(a6bVar, k52Var, (byte) 24));
                            TextView textView = a6bVar.N;
                            textView.setText(sc6.M0(2131745395, null));
                            textView.animate().cancel();
                            textView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(240L).setInterpolator(t43.h).start();
                            ValueAnimator valueAnimator = a6bVar.O;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            a6bVar.R = a6bVar.S;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            a6bVar.O = ofFloat;
                            ofFloat.addUpdateListener(new hoa(a6bVar, (byte) 12));
                            a6bVar.O.setRepeatCount(-1);
                            a6bVar.O.setRepeatMode(1);
                            a6bVar.O.setDuration(2400L);
                            a6bVar.O.setInterpolator(new LinearInterpolator());
                            a6bVar.O.start();
                            photoViewer16.f0.invalidate();
                            return;
                        } else if (b2 == 2) {
                            se8Var3.setCutOutState(true);
                            photoViewer16.g2(false, true);
                            photoViewer16.o5.g();
                            photoViewer16.f0.invalidate();
                            return;
                        } else {
                            photoViewer16.o5.l();
                            photoViewer16.o5.getThanosEffect();
                            a6b a6bVar2 = photoViewer16.o5;
                            a6bVar2.M = false;
                            a6bVar2.F = null;
                            ImageReceiver imageReceiver = photoViewer16.B4;
                            if (isEmpty || (bitmap = a6bVar2.L) == null) {
                                bitmap = a6bVar2.J;
                            }
                            imageReceiver.f0(bitmap);
                            photoViewer16.s5.setCutOutState(true);
                            photoViewer16.g2(false, true);
                            photoViewer16.e();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.d9;
                photoViewer17.u5.m(true, true);
                photoViewer17.v5.m(false, true);
                a6b a6bVar3 = photoViewer17.o5;
                if (a6bVar3 != null) {
                    a6bVar3.setOutlineVisible(false);
                }
                photoViewer17.N1 = true;
                ge8 ge8Var = photoViewer17.O1;
                if (ge8Var != null) {
                    ge8Var.setEraser(true);
                }
                photoViewer17.o2(4);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.d9;
                photoViewer18.u5.m(false, true);
                photoViewer18.v5.m(true, true);
                a6b a6bVar4 = photoViewer18.o5;
                if (a6bVar4 != null) {
                    a6bVar4.setOutlineVisible(false);
                }
                photoViewer18.N1 = false;
                ge8 ge8Var2 = photoViewer18.O1;
                if (ge8Var2 != null) {
                    ge8Var2.setEraser(false);
                }
                photoViewer18.o2(4);
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.d9;
                ge8 ge8Var3 = photoViewer19.O1;
                if (ge8Var3 != null) {
                    sbc sbcVar = ge8Var3.b;
                    if (sbcVar.a()) {
                        sbcVar.c();
                        return;
                    }
                }
                photoViewer19.o2(0);
                photoViewer19.o5.l();
                boolean isEmpty2 = TextUtils.isEmpty(((kp6) photoViewer19.f7.get(photoViewer19.O4)).i);
                a6b a6bVar5 = photoViewer19.o5;
                if (a6bVar5 != null && !a6bVar5.H) {
                    a6bVar5.M = false;
                    a6bVar5.F = null;
                }
                ImageReceiver imageReceiver2 = photoViewer19.B4;
                if (isEmpty2 || (bitmap2 = a6bVar5.L) == null) {
                    bitmap2 = a6bVar5.J;
                }
                imageReceiver2.f0(bitmap2);
                a6b a6bVar6 = photoViewer19.o5;
                if (a6bVar6 == null || !a6bVar6.H) {
                    photoViewer19.s5.setCutOutState(true);
                }
                photoViewer19.k2(true, true);
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.d9;
                if (photoViewer20.o5 != null) {
                    photoViewer20.x5.m(!se8Var.u0, true);
                    a6b a6bVar7 = photoViewer20.o5;
                    if (!photoViewer20.x5.u0 || photoViewer20.u5.u0 || photoViewer20.v5.u0) {
                        z = false;
                    }
                    a6bVar7.setOutlineVisible(z);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.d9;
                cv1 cv1Var = photoViewer21.k4;
                if (cv1Var != null && (y57Var = cv1Var.H5) != null && y57Var.o5() && !fd2.z(photoViewer21.U, 24, y57.B0(photoViewer21.k4.H5.k))) {
                    if (photoViewer21.l4 == null || (b = photoViewer21.k4.y5) == null) {
                        b = i87.b(photoViewer21.k4.H5.k.suggested_post);
                    }
                    if (!wza.R(photoViewer21.U, b.a)) {
                        cv1 cv1Var2 = photoViewer21.k4;
                        if (cv1Var2 != null) {
                            cv1Var2.vc(b);
                            return;
                        }
                        return;
                    }
                }
                if (photoViewer21.V1.o()) {
                    hn hnVar = photoViewer21.V1.w;
                    float f2 = -photoViewer21.X1;
                    photoViewer21.X1 = f2;
                    gl.B3(f2, hnVar, null);
                    yw0.APP_ERROR.a();
                    if (!ce7.s1(photoViewer21.U).M3() && ce7.s1(photoViewer21.U).l4.p1.f() > photoViewer21.V1.getCodePointCount()) {
                        photoViewer21.c2(photoViewer21.f0);
                        return;
                    }
                    return;
                }
                cv1 cv1Var3 = photoViewer21.k4;
                if (cv1Var3 != null && cv1Var3.W7() && ((g41Var = photoViewer21.k4.Y1) == null || g41Var.E3 == null)) {
                    photoViewer21.i2();
                    return;
                } else {
                    photoViewer21.F1(true, 0, 0, false, false, false);
                    return;
                }
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.d9;
                photoViewer22.a.a(false, true);
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.d9;
                if (photoViewer23.E != null && (ef8Var = photoViewer23.d) != null) {
                    ef8Var.W();
                    photoViewer23.A(true, false);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.d9;
                photoViewer24.l();
                if (!photoViewer24.K0()) {
                    if (photoViewer24.s1) {
                        if (photoViewer24.p8) {
                            TextureView textureView = photoViewer24.C2;
                            if (textureView instanceof bhc) {
                                bhc bhcVar = (bhc) textureView;
                                if (bhcVar.getVideoWidth() <= 0 || bhcVar.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer24.o2(1);
                    return;
                }
                return;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.d9;
                photoViewer25.K(-90.0f, false, null);
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.d9;
                photoViewer26.J();
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.d9;
                photoViewer27.l();
                if (!photoViewer27.K0()) {
                    if (photoViewer27.s1) {
                        if (photoViewer27.p8) {
                            TextureView textureView2 = photoViewer27.C2;
                            if (textureView2 instanceof bhc) {
                                bhc bhcVar2 = (bhc) textureView2;
                                if (bhcVar2.getVideoWidth() <= 0 || bhcVar2.getVideoHeight() <= 0) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    photoViewer27.o2(3);
                    return;
                }
                return;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.d9;
                if (view.getAlpha() >= 0.9f) {
                    photoViewer28.l();
                    if (!photoViewer28.K0()) {
                        if (photoViewer28.s1) {
                            if (photoViewer28.p8) {
                                TextureView textureView3 = photoViewer28.C2;
                                if (textureView3 instanceof bhc) {
                                    bhc bhcVar3 = (bhc) textureView3;
                                    if (bhcVar3.getVideoWidth() <= 0 || bhcVar3.getVideoHeight() <= 0) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        photoViewer28.o2(2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.d9;
                if (photoViewer29.o6 == null) {
                    yb8 yb8Var = new yb8(photoViewer29, (byte) 2);
                    if (!photoViewer29.J2) {
                        float stateOrientation = photoViewer29.R2 - photoViewer29.D1.b.getStateOrientation();
                        if (Math.abs(stateOrientation) > 180.0f) {
                            if (stateOrientation < 0.0f) {
                                stateOrientation += 360.0f;
                            } else {
                                stateOrientation = -(360.0f - stateOrientation);
                            }
                        }
                        photoViewer29.K(stateOrientation, photoViewer29.D1.b.getStateMirror(), yb8Var);
                        return;
                    }
                    yb8Var.run();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr30 = PhotoViewer.d9;
                if (photoViewer30.t4 == 1) {
                    k43 k43Var = photoViewer30.D1.b;
                    w33 w33Var = k43Var.H;
                    if (w33Var.a.isInProgress() || w33Var.h || k43Var.a.f0) {
                        return;
                    }
                }
                photoViewer30.e();
                photoViewer30.o2(0);
                return;
        }
    }
}
