package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class xkb implements ve9 {
    public final xlb a;

    public xkb(xlb xlbVar) {
        this.a = xlbVar;
    }

    public final void a() {
        gib a;
        xlb xlbVar = this.a;
        ArrayList<gib> content = xlbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            xlbVar.L1 = a;
        } else {
            a = gib.a(xlbVar.B0.getLayout(), xlbVar.B0.getContent());
            xlbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        xlbVar.P1 = i;
        ukb ukbVar = xlbVar.R0;
        if (ukbVar != null) {
            ukbVar.a(i);
        }
        dkb.a(xlbVar.c, xlbVar.L1);
        xlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        xlb xlbVar = this.a;
        clb clbVar = xlbVar.C0;
        if (clbVar != null && !xlbVar.T1 && !xlbVar.Q1 && clbVar.isInited()) {
            xlb xlbVar2 = this.a;
            if (xlbVar2.g0 == 0) {
                vm5 vm5Var = xlbVar2.n1;
                if (vm5Var != null) {
                    vm5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    xlb xlbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) xlbVar3.v2.get(xlbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                mj7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                po4 po4Var = this.a.s;
                if (q0) {
                    po4Var.c(null);
                } else {
                    po4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        xlb xlbVar = this.a;
        if (xlbVar.g0 == 0 && !xlbVar.Q1 && !xlbVar.R1) {
            Activity activity = xlbVar.b;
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
                xlbVar.d(true);
            }
        }
    }

    public final void d() {
        clb clbVar;
        xlb xlbVar = this.a;
        if (!xlbVar.Q1 && !xlbVar.T1 && xlbVar.g0 == 0 && (clbVar = xlbVar.C0) != null && clbVar.isInited()) {
            xlbVar.X0.f(true);
            File file = xlbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                xlbVar.H1 = null;
            }
            ud1 ud1Var = xlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            xlbVar.H1 = gib.w(xlbVar.c, "jpg");
            xlbVar.Q1 = true;
            xlbVar.n();
            xlbVar.d2 = false;
            if (xlbVar.C0.isFrontface() && xlbVar.u2 == 1) {
                xlbVar.o();
            }
            if (xlbVar.q0()) {
                po4 po4Var = xlbVar.s;
                ip9 ip9Var = new ip9(this, (byte) 20);
                po4Var.h(po4Var.p);
                po4Var.e(1.0f, 320L, new ko4(po4Var, ip9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        xlb xlbVar = this.a;
        if (!xlbVar.S1 && xlbVar.R1) {
            xlbVar.S1 = true;
            vkb vkbVar = new vkb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            bm.g3(vkbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        clb clbVar;
        xlb xlbVar = this.a;
        if (!xlbVar.R1 && !xlbVar.S1 && !xlbVar.T1 && xlbVar.g0 == 0 && (clbVar = xlbVar.C0) != null && clbVar.getCameraSession() != null) {
            vm5 vm5Var = xlbVar.m1;
            if (vm5Var != null) {
                vm5Var.f(true);
            }
            vm5 vm5Var2 = xlbVar.n1;
            if (vm5Var2 != null) {
                vm5Var2.f(true);
            }
            xlbVar.X0.f(true);
            xlbVar.R1 = true;
            ud1 ud1Var = xlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            File file = xlbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                xlbVar.H1 = null;
            }
            xlbVar.H1 = gib.w(xlbVar.c, "mp4");
            xlbVar.n();
            xlbVar.d2 = false;
            if (xlbVar.C0.isFrontface() && xlbVar.u2 == 1) {
                xlbVar.o();
            }
            if (xlbVar.q0()) {
                xlbVar.s.c(new wkb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        xlb xlbVar = this.a;
        if (xlbVar.C0 != null) {
            CameraController.getInstance().recordVideo(xlbVar.C0.getCameraSessionObject(), xlbVar.H1, false, new npa(this, (byte) 21), new wkb(this, runnable, z), xlbVar.C0, true);
            boolean z3 = true;
            if (xlbVar.P1 != 1) {
                xlbVar.P1 = 1;
                xlbVar.J0.a(false, true);
                if (xlbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xlbVar.i0(z2, true);
                xlbVar.R0.a(xlbVar.P1);
                we9 we9Var = xlbVar.P0;
                if (xlbVar.P1 != 1) {
                    z3 = false;
                }
                we9Var.o0 = -1.0f;
                we9Var.p0 = z3;
                we9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.zmc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xkb.h(zmc):void");
    }
}
