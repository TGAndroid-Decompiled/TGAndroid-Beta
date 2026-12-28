package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class xib implements ce9 {
    public final xjb a;

    public xib(xjb xjbVar) {
        this.a = xjbVar;
    }

    public final void a() {
        kgb a;
        xjb xjbVar = this.a;
        ArrayList<kgb> content = xjbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            xjbVar.O1 = a;
        } else {
            a = kgb.a(xjbVar.E0.getLayout(), xjbVar.E0.getContent());
            xjbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        xjbVar.S1 = i;
        uib uibVar = xjbVar.U0;
        if (uibVar != null) {
            uibVar.a(i);
        }
        fb1.a(xjbVar.c, xjbVar.O1);
        xjbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        xjb xjbVar = this.a;
        cjb cjbVar = xjbVar.F0;
        if (cjbVar != null && !xjbVar.W1 && !xjbVar.T1 && cjbVar.isInited()) {
            xjb xjbVar2 = this.a;
            if (xjbVar2.j0 == 0) {
                ym5 ym5Var = xjbVar2.q1;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                    xjb xjbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) xjbVar3.y2.get(xjbVar3.x2)).commit();
                }
                this.a.F0.switchCamera();
                gj7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                ip4 ip4Var = this.a.s;
                if (q0) {
                    ip4Var.c(null);
                } else {
                    ip4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        xjb xjbVar = this.a;
        if (xjbVar.j0 == 0 && !xjbVar.T1 && !xjbVar.U1) {
            Activity activity = xjbVar.b;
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
                xjbVar.d(true);
            }
        }
    }

    public final void d() {
        cjb cjbVar;
        xjb xjbVar = this.a;
        if (!xjbVar.T1 && !xjbVar.W1 && xjbVar.j0 == 0 && (cjbVar = xjbVar.F0) != null && cjbVar.isInited()) {
            xjbVar.a1.f(true);
            File file = xjbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                xjbVar.K1 = null;
            }
            wd1 wd1Var = xjbVar.G0;
            if (wd1Var != null) {
                wd1Var.g(true);
            }
            xjbVar.K1 = kgb.w(xjbVar.c, "jpg");
            xjbVar.T1 = true;
            xjbVar.n();
            xjbVar.g2 = false;
            if (xjbVar.F0.isFrontface() && xjbVar.x2 == 1) {
                xjbVar.o();
            }
            if (xjbVar.q0()) {
                ip4 ip4Var = xjbVar.s;
                mo9 mo9Var = new mo9(this, (byte) 22);
                ip4Var.h(ip4Var.p);
                ip4Var.e(1.0f, 320L, new dp4(ip4Var, mo9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        xjb xjbVar = this.a;
        if (!xjbVar.V1 && xjbVar.U1) {
            xjbVar.V1 = true;
            vib vibVar = new vib(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            nm.i3(vibVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        cjb cjbVar;
        xjb xjbVar = this.a;
        if (!xjbVar.U1 && !xjbVar.V1 && !xjbVar.W1 && xjbVar.j0 == 0 && (cjbVar = xjbVar.F0) != null && cjbVar.getCameraSession() != null) {
            ym5 ym5Var = xjbVar.p1;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = xjbVar.q1;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
            }
            xjbVar.a1.f(true);
            xjbVar.U1 = true;
            wd1 wd1Var = xjbVar.G0;
            if (wd1Var != null) {
                wd1Var.g(true);
            }
            File file = xjbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                xjbVar.K1 = null;
            }
            xjbVar.K1 = kgb.w(xjbVar.c, "mp4");
            xjbVar.n();
            xjbVar.g2 = false;
            if (xjbVar.F0.isFrontface() && xjbVar.x2 == 1) {
                xjbVar.o();
            }
            if (xjbVar.q0()) {
                xjbVar.s.c(new wib(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        xjb xjbVar = this.a;
        if (xjbVar.F0 != null) {
            CameraController.getInstance().recordVideo(xjbVar.F0.getCameraSessionObject(), xjbVar.K1, false, new saa(this, (byte) 26), new wib(this, runnable, z), xjbVar.F0, true);
            boolean z3 = true;
            if (xjbVar.S1 != 1) {
                xjbVar.S1 = 1;
                xjbVar.M0.a(false, true);
                if (xjbVar.S1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xjbVar.i0(z2, true);
                xjbVar.U0.a(xjbVar.S1);
                de9 de9Var = xjbVar.S0;
                if (xjbVar.S1 != 1) {
                    z3 = false;
                }
                de9Var.r0 = -1.0f;
                de9Var.s0 = z3;
                de9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.d8f r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xib.h(d8f):void");
    }
}
