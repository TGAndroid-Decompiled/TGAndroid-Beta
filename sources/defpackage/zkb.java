package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class zkb implements xe9 {
    public final zlb a;

    public zkb(zlb zlbVar) {
        this.a = zlbVar;
    }

    public final void a() {
        iib a;
        zlb zlbVar = this.a;
        ArrayList<iib> content = zlbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            zlbVar.L1 = a;
        } else {
            a = iib.a(zlbVar.B0.getLayout(), zlbVar.B0.getContent());
            zlbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        zlbVar.P1 = i;
        wkb wkbVar = zlbVar.R0;
        if (wkbVar != null) {
            wkbVar.a(i);
        }
        fkb.a(zlbVar.c, zlbVar.L1);
        zlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        zlb zlbVar = this.a;
        elb elbVar = zlbVar.C0;
        if (elbVar != null && !zlbVar.T1 && !zlbVar.Q1 && elbVar.isInited()) {
            zlb zlbVar2 = this.a;
            if (zlbVar2.g0 == 0) {
                xm5 xm5Var = zlbVar2.n1;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    zlb zlbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) zlbVar3.v2.get(zlbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                oj7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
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
        zlb zlbVar = this.a;
        if (zlbVar.g0 == 0 && !zlbVar.Q1 && !zlbVar.R1) {
            Activity activity = zlbVar.b;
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
                zlbVar.d(true);
            }
        }
    }

    public final void d() {
        elb elbVar;
        zlb zlbVar = this.a;
        if (!zlbVar.Q1 && !zlbVar.T1 && zlbVar.g0 == 0 && (elbVar = zlbVar.C0) != null && elbVar.isInited()) {
            zlbVar.X0.f(true);
            File file = zlbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                zlbVar.H1 = null;
            }
            ud1 ud1Var = zlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            zlbVar.H1 = iib.w(zlbVar.c, "jpg");
            zlbVar.Q1 = true;
            zlbVar.n();
            zlbVar.d2 = false;
            if (zlbVar.C0.isFrontface() && zlbVar.u2 == 1) {
                zlbVar.o();
            }
            if (zlbVar.q0()) {
                po4 po4Var = zlbVar.s;
                kp9 kp9Var = new kp9(this, (byte) 20);
                po4Var.h(po4Var.p);
                po4Var.e(1.0f, 320L, new ko4(po4Var, kp9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        zlb zlbVar = this.a;
        if (!zlbVar.S1 && zlbVar.R1) {
            zlbVar.S1 = true;
            xkb xkbVar = new xkb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            bm.g3(xkbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        elb elbVar;
        zlb zlbVar = this.a;
        if (!zlbVar.R1 && !zlbVar.S1 && !zlbVar.T1 && zlbVar.g0 == 0 && (elbVar = zlbVar.C0) != null && elbVar.getCameraSession() != null) {
            xm5 xm5Var = zlbVar.m1;
            if (xm5Var != null) {
                xm5Var.f(true);
            }
            xm5 xm5Var2 = zlbVar.n1;
            if (xm5Var2 != null) {
                xm5Var2.f(true);
            }
            zlbVar.X0.f(true);
            zlbVar.R1 = true;
            ud1 ud1Var = zlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            File file = zlbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                zlbVar.H1 = null;
            }
            zlbVar.H1 = iib.w(zlbVar.c, "mp4");
            zlbVar.n();
            zlbVar.d2 = false;
            if (zlbVar.C0.isFrontface() && zlbVar.u2 == 1) {
                zlbVar.o();
            }
            if (zlbVar.q0()) {
                zlbVar.s.c(new ykb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        zlb zlbVar = this.a;
        if (zlbVar.C0 != null) {
            CameraController.getInstance().recordVideo(zlbVar.C0.getCameraSessionObject(), zlbVar.H1, false, new ppa(this, (byte) 21), new ykb(this, runnable, z), zlbVar.C0, true);
            boolean z3 = true;
            if (zlbVar.P1 != 1) {
                zlbVar.P1 = 1;
                zlbVar.J0.a(false, true);
                if (zlbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zlbVar.i0(z2, true);
                zlbVar.R0.a(zlbVar.P1);
                ye9 ye9Var = zlbVar.P0;
                if (zlbVar.P1 != 1) {
                    z3 = false;
                }
                ye9Var.o0 = -1.0f;
                ye9Var.p0 = z3;
                ye9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.cnc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zkb.h(cnc):void");
    }
}
