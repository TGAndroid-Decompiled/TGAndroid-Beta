package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ye5 implements oj8 {
    public static ye5 e;
    public sj8 a;
    public ve5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, me2 me2Var) {
        ab5 ab5Var;
        ArrayList arrayList = me2Var.f;
        ArrayList arrayList2 = new ArrayList();
        fd5 fd5Var = fd5.o5;
        ne2 ne2Var = null;
        if (fd5Var != null && (ab5Var = fd5Var.P3) != null && ab5Var.b) {
            ne2Var = ab5Var.e;
        }
        if (ne2Var != null && c(me2Var, ne2Var, j)) {
            arrayList2.add(ne2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ne2 ne2Var2 = (ne2) arrayList.get(i);
            if (ne2Var2 != ne2Var && c(me2Var, ne2Var2, j)) {
                arrayList2.add(ne2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(me2 me2Var, ne2 ne2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (ne2Var != me2Var.z && (groupCallParticipant = ne2Var.a) != null && !groupCallParticipant.self) {
            long C1 = u87.C1(groupCallParticipant.peer);
            if (C1 != j && me2Var.d.f(C1) != null) {
                boolean z = ne2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = ne2Var.a;
                if (z) {
                    tL_groupCallParticipantVideo = groupCallParticipant2.presentation;
                } else {
                    tL_groupCallParticipantVideo = groupCallParticipant2.video;
                }
                if (tL_groupCallParticipantVideo != null) {
                    if (z) {
                        str = groupCallParticipant2.presentationEndpoint;
                    } else {
                        str = groupCallParticipant2.videoEndpoint;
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

    public static void e() {
        sj8 sj8Var;
        ?? r4;
        ye5 ye5Var = e;
        if (ye5Var != null && (sj8Var = ye5Var.a) != null && sj8Var.f()) {
            ne5 ne5Var = ne5.f0;
            sj8 sj8Var2 = e.a;
            boolean z = false;
            if (ne5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (ne5Var != null && ne5Var.r) {
                z = true;
            }
            byte b = sj8Var2.c;
            if (b != 3) {
                sj8Var2.g = r4;
                sj8Var2.h = z;
                if (b == 2) {
                    sj8Var2.d = r4;
                } else {
                    sj8Var2.c = r4;
                }
                sj8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        tw9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        me2 me2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            ye5 ye5Var = e;
            ye5 ye5Var2 = ye5Var;
            if (ye5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                ye5Var2 = obj;
            }
            sj8 sj8Var = ye5Var2.a;
            if (sj8Var == null || !sj8Var.f()) {
                e.a = fe3.b().h(e);
                e();
            }
            ye5 ye5Var3 = e;
            if (ye5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    me2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && me2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), me2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        ne2 ne2Var = (ne2) a.get(i);
                        float f2 = ne2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = ne2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = ne2Var.a;
                        if (z) {
                            str = groupCallParticipant.presentationEndpoint;
                        } else {
                            str = groupCallParticipant.videoEndpoint;
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(Math.round(fArr[i] * 100.0f));
                        sb.append(';');
                    }
                    String sb2 = sb.toString();
                    if (!sb2.equals(ye5Var3.d)) {
                        ye5Var3.d = sb2;
                        ye5Var3.c = x0f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        ye5 ye5Var4 = e;
        if (ye5Var4 != null) {
            e = null;
            sj8 sj8Var2 = ye5Var4.a;
            if (sj8Var2 != null) {
                ye5Var4.a = null;
                sj8Var2.h();
            }
        }
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean B0() {
        return true;
    }

    @Override
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override
    public final void C0(int i) {
        la1.b(i, true);
        pl.f3(new ho3((byte) 16), 300L);
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View G(LaunchActivity launchActivity) {
        return new ve5(this, launchActivity);
    }

    @Override
    public final void H(View view) {
        ((ve5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override
    public final View M() {
        return null;
    }

    @Override
    public final boolean N() {
        if (fd5.o5 != null && fd5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final int S() {
        float f;
        ve5 ve5Var = this.b;
        if (ve5Var != null) {
            f = ve5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean W() {
        me2 me2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            me2Var = sharedInstance2.groupCall;
        } else {
            me2Var = null;
        }
        if (sharedInstance != null && me2Var != null && !sharedInstance.isHangingUp() && !me2Var.k()) {
            TLRPC.GroupCall groupCall = me2Var.b;
            if (groupCall == null || !groupCall.rtmp_stream) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final jl8 a0() {
        return null;
    }

    @Override
    public final boolean c0() {
        return true;
    }

    @Override
    public final void e0() {
        this.a = null;
        fd5 fd5Var = fd5.o5;
        if (fd5Var != null && fd5Var.getWindow() != null) {
            fd5Var.getWindow().getDecorView().setVisibility(0);
        }
        pl.e3(new ho3((byte) 16));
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
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        la1.a = false;
        ((ve5) view).h();
        ve5 ve5Var = this.b;
        if (ve5Var == view) {
            this.c = ve5Var.n;
            this.b = null;
        }
        fd5 fd5Var = fd5.o5;
        if (fd5Var != null) {
            if (fd5Var.getWindow() != null) {
                fd5Var.getWindow().getDecorView().setVisibility(0);
            }
            fd5Var.i1();
        }
        ne5.k(view.getContext());
    }

    @Override
    public final void l0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        la1.a = z;
        this.b = (ve5) view;
        fd5 fd5Var = fd5.o5;
        if (fd5Var != null) {
            fd5Var.h1();
            if (fd5Var.getWindow() != null) {
                fd5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        ve5 ve5Var = this.b;
        if (!ve5Var.w) {
            ve5Var.w = true;
            ve5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            ve5Var.H = la1.c();
            ve5Var.f.a();
            ve5Var.i(true);
            pl.f3(ve5Var.J, 250L);
        }
        ne5.k(view.getContext());
    }

    @Override
    public final int o0() {
        return 1000;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
        la1.a(i, arrayList, true);
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void O(tj8 tj8Var) {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T(float f) {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
