package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class xmb implements sg9 {
    public final xnb a;

    public xmb(xnb xnbVar) {
        this.a = xnbVar;
    }

    public final void a() {
        hkb a;
        xnb xnbVar = this.a;
        ArrayList<hkb> content = xnbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            xnbVar.L1 = a;
        } else {
            a = hkb.a(xnbVar.B0.getLayout(), xnbVar.B0.getContent());
            xnbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        xnbVar.P1 = i;
        umb umbVar = xnbVar.R0;
        if (umbVar != null) {
            umbVar.a(i);
        }
        dmb.a(xnbVar.c, xnbVar.L1);
        xnbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        xnb xnbVar = this.a;
        cnb cnbVar = xnbVar.C0;
        if (cnbVar != null && !xnbVar.T1 && !xnbVar.Q1 && cnbVar.isInited()) {
            xnb xnbVar2 = this.a;
            if (xnbVar2.g0 == 0) {
                in5 in5Var = xnbVar2.n1;
                if (in5Var != null) {
                    in5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    xnb xnbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) xnbVar3.v2.get(xnbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                pk7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                no4 no4Var = this.a.s;
                if (q0) {
                    no4Var.c(null);
                } else {
                    no4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        xnb xnbVar = this.a;
        if (xnbVar.g0 == 0 && !xnbVar.Q1 && !xnbVar.R1) {
            Activity activity = xnbVar.b;
            if (activity != null) {
                boolean z2 = false;
                if (Build.VERSION.SDK_INT >= 33) {
                    if (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                        z2 = true;
                    }
                    if (z2) {
                        activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 114);
                    }
                } else {
                    if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        z2 = true;
                    }
                    if (z2) {
                        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                    }
                }
                z = !z2;
            } else {
                z = true;
            }
            if (z) {
                xnbVar.d(true);
            }
        }
    }

    public final void d() {
        cnb cnbVar;
        xnb xnbVar = this.a;
        if (!xnbVar.Q1 && !xnbVar.T1 && xnbVar.g0 == 0 && (cnbVar = xnbVar.C0) != null && cnbVar.isInited()) {
            xnbVar.X0.f(true);
            File file = xnbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                xnbVar.H1 = null;
            }
            rd1 rd1Var = xnbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            xnbVar.H1 = hkb.w(xnbVar.c, "jpg");
            xnbVar.Q1 = true;
            xnbVar.n();
            xnbVar.d2 = false;
            if (xnbVar.C0.isFrontface() && xnbVar.u2 == 1) {
                xnbVar.o();
            }
            if (xnbVar.q0()) {
                no4 no4Var = xnbVar.s;
                gr9 gr9Var = new gr9(this, (byte) 23);
                no4Var.h(no4Var.p);
                no4Var.e(1.0f, 320L, new io4(no4Var, gr9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        xnb xnbVar = this.a;
        if (!xnbVar.S1 && xnbVar.R1) {
            xnbVar.S1 = true;
            vmb vmbVar = new vmb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            bm.h3(vmbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        cnb cnbVar;
        xnb xnbVar = this.a;
        if (!xnbVar.R1 && !xnbVar.S1 && !xnbVar.T1 && xnbVar.g0 == 0 && (cnbVar = xnbVar.C0) != null && cnbVar.getCameraSession() != null) {
            in5 in5Var = xnbVar.m1;
            if (in5Var != null) {
                in5Var.f(true);
            }
            in5 in5Var2 = xnbVar.n1;
            if (in5Var2 != null) {
                in5Var2.f(true);
            }
            xnbVar.X0.f(true);
            xnbVar.R1 = true;
            rd1 rd1Var = xnbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            File file = xnbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                xnbVar.H1 = null;
            }
            xnbVar.H1 = hkb.w(xnbVar.c, "mp4");
            xnbVar.n();
            xnbVar.d2 = false;
            if (xnbVar.C0.isFrontface() && xnbVar.u2 == 1) {
                xnbVar.o();
            }
            if (xnbVar.q0()) {
                xnbVar.s.c(new wmb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        xnb xnbVar = this.a;
        if (xnbVar.C0 != null) {
            CameraController.getInstance().recordVideo(xnbVar.C0.getCameraSessionObject(), xnbVar.H1, false, new eea(this, (byte) 25), new wmb(this, runnable, z), xnbVar.C0, true);
            boolean z3 = true;
            if (xnbVar.P1 != 1) {
                xnbVar.P1 = 1;
                xnbVar.J0.a(false, true);
                if (xnbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xnbVar.i0(z2, true);
                xnbVar.R0.a(xnbVar.P1);
                tg9 tg9Var = xnbVar.P0;
                if (xnbVar.P1 != 1) {
                    z3 = false;
                }
                tg9Var.o0 = -1.0f;
                tg9Var.p0 = z3;
                tg9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.cqc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xmb.h(cqc):void");
    }
}
