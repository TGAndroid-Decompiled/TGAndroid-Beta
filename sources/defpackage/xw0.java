package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class xw0 implements sj8 {
    public static xw0 e;
    public float a;
    public Object b = new SparseIntArray();
    public Object c = new SparseIntArray();
    public Serializable d = {ave.A6, ave.o8, ave.A8, ave.y8, ave.z8, ave.C5, ave.rj};

    public static ArrayList a(long j, ed2 ed2Var) {
        dc5 dc5Var;
        ArrayList arrayList = ed2Var.f;
        ArrayList arrayList2 = new ArrayList();
        rd5 rd5Var = rd5.r5;
        fd2 fd2Var = null;
        if (rd5Var != null && (dc5Var = rd5Var.S3) != null && dc5Var.b) {
            fd2Var = dc5Var.e;
        }
        if (fd2Var != null && c(ed2Var, fd2Var, j)) {
            arrayList2.add(fd2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            fd2 fd2Var2 = (fd2) arrayList.get(i);
            if (fd2Var2 != fd2Var && c(ed2Var, fd2Var2, j)) {
                arrayList2.add(fd2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(ed2 ed2Var, fd2 fd2Var, long j) {
        xyb xybVar;
        yyb yybVar;
        String str;
        if (fd2Var != ed2Var.z && (xybVar = fd2Var.a) != null && !xybVar.self) {
            long G1 = z77.G1(xybVar.peer);
            if (G1 != j && ed2Var.d.f(G1) != null) {
                boolean z = fd2Var.b;
                xyb xybVar2 = fd2Var.a;
                if (z) {
                    yybVar = xybVar2.presentation;
                } else {
                    yybVar = xybVar2.video;
                }
                if (yybVar != null) {
                    if (z) {
                        str = xybVar2.presentationEndpoint;
                    } else {
                        str = xybVar2.videoEndpoint;
                    }
                    if (str != null) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void d() {
        vj8 vj8Var;
        ?? r4;
        xw0 xw0Var = e;
        if (xw0Var != null && (vj8Var = (vj8) xw0Var.b) != null && vj8Var.f()) {
            we5 we5Var = we5.i0;
            vj8 vj8Var2 = (vj8) e.b;
            boolean z = false;
            if (we5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (we5Var != null && we5Var.r) {
                z = true;
            }
            byte b = vj8Var2.c;
            if (b != 3) {
                vj8Var2.g = r4;
                vj8Var2.h = z;
                if (b == 2) {
                    vj8Var2.d = r4;
                } else {
                    vj8Var2.c = r4;
                }
                vj8Var2.b.d();
            }
        }
    }

    public static void h() {
        float f;
        String str;
        iv9.n();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            xw0 xw0Var = e;
            xw0 xw0Var2 = xw0Var;
            if (xw0Var == null) {
                ?? obj = new Object();
                obj.a = 1.0f;
                e = obj;
                xw0Var2 = obj;
            }
            vj8 vj8Var = (vj8) xw0Var2.b;
            if (vj8Var == null || !vj8Var.f()) {
                e.b = gd3.c().h(e);
                d();
            }
            xw0 xw0Var3 = e;
            if (((cf5) xw0Var3.c) == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    ed2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && ed2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), ed2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        fd2 fd2Var = (fd2) a.get(i);
                        float f2 = fd2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = fd2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        xyb xybVar = fd2Var.a;
                        if (z) {
                            str = xybVar.presentationEndpoint;
                        } else {
                            str = xybVar.videoEndpoint;
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(Math.round(fArr[i] * 100.0f));
                        sb.append(';');
                    }
                    String sb2 = sb.toString();
                    if (!sb2.equals((String) xw0Var3.d)) {
                        xw0Var3.d = sb2;
                        xw0Var3.a = k4i.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            ((vj8) e.b).e();
            return;
        }
        xw0 xw0Var4 = e;
        if (xw0Var4 != null) {
            e = null;
            vj8 vj8Var2 = (vj8) xw0Var4.b;
            if (vj8Var2 != null) {
                xw0Var4.b = null;
                vj8Var2.h();
            }
        }
    }

    @Override
    public final boolean B(boolean z, float f, d3a d3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return new cf5(this, launchActivity);
    }

    @Override
    public final void K(View view) {
        ((cf5) view).h();
        if (((cf5) this.c) == view) {
            this.c = null;
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final View O() {
        return null;
    }

    @Override
    public final boolean P() {
        if (rd5.r5 != null && rd5.s5) {
            return true;
        }
        return false;
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int X() {
        float f;
        cf5 cf5Var = (cf5) this.c;
        if (cf5Var != null) {
            f = cf5Var.n;
        } else {
            f = this.a;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean Z() {
        ed2 ed2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            ed2Var = sharedInstance2.groupCall;
        } else {
            ed2Var = null;
        }
        if (sharedInstance != null && ed2Var != null && !sharedInstance.isHangingUp() && !ed2Var.k()) {
            tyb tybVar = ed2Var.b;
            if (tybVar == null || !tybVar.rtmp_stream) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int b(int i) {
        return en2.f(this.a, ((SparseIntArray) this.b).get(i), ((SparseIntArray) this.c).get(i));
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final nl8 d0() {
        return null;
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final void f0() {
        this.b = null;
        rd5 rd5Var = rd5.r5;
        if (rd5Var != null && rd5Var.getWindow() != null) {
            rd5Var.getWindow().getDecorView().setVisibility(0);
        }
        pm.h3(new hp3((byte) 14));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void i0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        q5h.a = z;
        this.c = (cf5) view;
        rd5 rd5Var = rd5.r5;
        if (rd5Var != null) {
            rd5Var.i1();
            if (rd5Var.getWindow() != null) {
                rd5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        cf5 cf5Var = (cf5) this.c;
        if (!cf5Var.w) {
            cf5Var.w = true;
            cf5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            cf5Var.K = q5h.c();
            cf5Var.f.a();
            cf5Var.i(true);
            pm.i3(cf5Var.M, 250L);
        }
        we5.k(view.getContext());
    }

    public final void j(a aVar, float f) {
        this.a = f;
        int i = ave.A6;
        aVar.setTitleColor(b(i));
        aVar.setSubtitleColor(ave.q1(0.45f, b(i)));
        aVar.L(b(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(b(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(b(ave.o8), false);
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        q5h.a = false;
        ((cf5) view).h();
        cf5 cf5Var = (cf5) this.c;
        if (cf5Var == view) {
            this.a = cf5Var.n;
            this.c = null;
        }
        rd5 rd5Var = rd5.r5;
        if (rd5Var != null) {
            if (rd5Var.getWindow() != null) {
                rd5Var.getWindow().getDecorView().setVisibility(0);
            }
            rd5Var.j1();
        }
        we5.k(view.getContext());
    }

    @Override
    public final int m() {
        return 10;
    }

    @Override
    public final int m0() {
        return 1000;
    }

    public final void n(SparseIntArray sparseIntArray, int i, wue wueVar) {
        int i2;
        int i3;
        int[] iArr = (int[]) this.d;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, ave.u0(i5, wueVar));
                i4++;
            }
            return;
        }
        if (en2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int p = en2.p(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != ave.A8 && i6 != ave.y8 && i6 != ave.z8 && i6 != (i3 = ave.C5)) {
                if (i6 == ave.rj) {
                    sparseIntArray.put(i6, en2.f(0.5f, i, i2));
                } else if (i6 != ave.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, p);
                }
            } else {
                sparseIntArray.put(i6, ave.u0(i6, wueVar));
            }
            i4++;
        }
    }

    @Override
    public final ts9 p0() {
        return null;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
        q5h.a(i, arrayList, true);
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean x() {
        return true;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void z0(int i) {
        q5h.b(i, true);
        pm.i3(new hp3((byte) 14), 300L);
    }

    @Override
    public final void U() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void N(View view) {
    }

    @Override
    public final void R(wj8 wj8Var) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
