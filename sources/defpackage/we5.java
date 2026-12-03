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
public final class we5 implements nj8 {
    public static we5 e;
    public rj8 a;
    public te5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, le2 le2Var) {
        ya5 ya5Var;
        ArrayList arrayList = le2Var.f;
        ArrayList arrayList2 = new ArrayList();
        dd5 dd5Var = dd5.o5;
        me2 me2Var = null;
        if (dd5Var != null && (ya5Var = dd5Var.P3) != null && ya5Var.b) {
            me2Var = ya5Var.e;
        }
        if (me2Var != null && c(le2Var, me2Var, j)) {
            arrayList2.add(me2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            me2 me2Var2 = (me2) arrayList.get(i);
            if (me2Var2 != me2Var && c(le2Var, me2Var2, j)) {
                arrayList2.add(me2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(le2 le2Var, me2 me2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String str;
        if (me2Var != le2Var.z && (groupCallParticipant = me2Var.a) != null && !groupCallParticipant.self) {
            long B1 = s87.B1(groupCallParticipant.peer);
            if (B1 != j && le2Var.d.f(B1) != null) {
                boolean z = me2Var.b;
                TLRPC.GroupCallParticipant groupCallParticipant2 = me2Var.a;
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
        rj8 rj8Var;
        ?? r4;
        we5 we5Var = e;
        if (we5Var != null && (rj8Var = we5Var.a) != null && rj8Var.f()) {
            le5 le5Var = le5.f0;
            rj8 rj8Var2 = e.a;
            boolean z = false;
            if (le5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (le5Var != null && le5Var.r) {
                z = true;
            }
            byte b = rj8Var2.c;
            if (b != 3) {
                rj8Var2.g = r4;
                rj8Var2.h = z;
                if (b == 2) {
                    rj8Var2.d = r4;
                } else {
                    rj8Var2.c = r4;
                }
                rj8Var2.b.d();
            }
        }
    }

    public static void f() {
        float f;
        String str;
        sw9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        le2 le2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            we5 we5Var = e;
            we5 we5Var2 = we5Var;
            if (we5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                we5Var2 = obj;
            }
            rj8 rj8Var = we5Var2.a;
            if (rj8Var == null || !rj8Var.f()) {
                e.a = ee3.b().h(e);
                e();
            }
            we5 we5Var3 = e;
            if (we5Var3.b == null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                if (sharedInstance3 != null) {
                    le2Var = sharedInstance3.groupCall;
                }
                if (sharedInstance2 != null && le2Var != null) {
                    ArrayList a = a(sharedInstance2.getSelfId(), le2Var);
                    int max = Math.max(1, a.size());
                    float[] fArr = new float[max];
                    float[] fArr2 = new float[max];
                    Arrays.fill(fArr2, 1.0f);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < a.size(); i++) {
                        me2 me2Var = (me2) a.get(i);
                        float f2 = me2Var.c;
                        if (f2 <= 0.0f) {
                            f2 = 0.0f;
                        }
                        fArr[i] = f2;
                        boolean z = me2Var.b;
                        if (z) {
                            f = 2.0f;
                        } else {
                            f = 1.0f;
                        }
                        fArr2[i] = f;
                        TLRPC.GroupCallParticipant groupCallParticipant = me2Var.a;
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
                    if (!sb2.equals(we5Var3.d)) {
                        we5Var3.d = sb2;
                        we5Var3.c = x0f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        we5 we5Var4 = e;
        if (we5Var4 != null) {
            e = null;
            rj8 rj8Var2 = we5Var4.a;
            if (rj8Var2 != null) {
                we5Var4.a = null;
                rj8Var2.h();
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
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
    }

    @Override
    public final void C0(int i) {
        ka1.b(i, true);
        ol.e3(new go3((byte) 16), 300L);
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
        return new te5(this, launchActivity);
    }

    @Override
    public final void H(View view) {
        ((te5) view).h();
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
        if (dd5.o5 != null && dd5.p5) {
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
        te5 te5Var = this.b;
        if (te5Var != null) {
            f = te5Var.n;
        } else {
            f = this.c;
        }
        return Math.round(f * 1000.0f);
    }

    @Override
    public final boolean W() {
        le2 le2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            le2Var = sharedInstance2.groupCall;
        } else {
            le2Var = null;
        }
        if (sharedInstance != null && le2Var != null && !sharedInstance.isHangingUp() && !le2Var.k()) {
            TLRPC.GroupCall groupCall = le2Var.b;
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
    public final il8 a0() {
        return null;
    }

    @Override
    public final boolean c0() {
        return true;
    }

    @Override
    public final void e0() {
        this.a = null;
        dd5 dd5Var = dd5.o5;
        if (dd5Var != null && dd5Var.getWindow() != null) {
            dd5Var.getWindow().getDecorView().setVisibility(0);
        }
        ol.d3(new go3((byte) 16));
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
        ka1.a = false;
        ((te5) view).h();
        te5 te5Var = this.b;
        if (te5Var == view) {
            this.c = te5Var.n;
            this.b = null;
        }
        dd5 dd5Var = dd5.o5;
        if (dd5Var != null) {
            if (dd5Var.getWindow() != null) {
                dd5Var.getWindow().getDecorView().setVisibility(0);
            }
            dd5Var.i1();
        }
        le5.k(view.getContext());
    }

    @Override
    public final void l0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ka1.a = z;
        this.b = (te5) view;
        dd5 dd5Var = dd5.o5;
        if (dd5Var != null) {
            dd5Var.h1();
            if (dd5Var.getWindow() != null) {
                dd5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        te5 te5Var = this.b;
        if (!te5Var.w) {
            te5Var.w = true;
            te5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            te5Var.H = ka1.c();
            te5Var.f.a();
            te5Var.i(true);
            ol.e3(te5Var.J, 250L);
        }
        le5.k(view.getContext());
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
        ka1.a(i, arrayList, true);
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
    public final void O(sj8 sj8Var) {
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
