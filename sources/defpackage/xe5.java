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
public final class xe5 implements oj8 {
    public static xe5 e;
    public sj8 a;
    public ue5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, le2 le2Var) {
        za5 za5Var;
        ArrayList arrayList = le2Var.f;
        ArrayList arrayList2 = new ArrayList();
        ed5 ed5Var = ed5.o5;
        me2 me2Var = null;
        if (ed5Var != null && (za5Var = ed5Var.P3) != null && za5Var.b) {
            me2Var = za5Var.e;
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
            long B1 = t87.B1(groupCallParticipant.peer);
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
        sj8 sj8Var;
        ?? r4;
        xe5 xe5Var = e;
        if (xe5Var != null && (sj8Var = xe5Var.a) != null && sj8Var.f()) {
            me5 me5Var = me5.f0;
            sj8 sj8Var2 = e.a;
            boolean z = false;
            if (me5Var != null) {
                r4 = 1;
            } else {
                r4 = 0;
            }
            if (me5Var != null && me5Var.r) {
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
        le2 le2Var = null;
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            xe5 xe5Var = e;
            xe5 xe5Var2 = xe5Var;
            if (xe5Var == null) {
                ?? obj = new Object();
                obj.c = 1.0f;
                e = obj;
                xe5Var2 = obj;
            }
            sj8 sj8Var = xe5Var2.a;
            if (sj8Var == null || !sj8Var.f()) {
                e.a = ee3.b().h(e);
                e();
            }
            xe5 xe5Var3 = e;
            if (xe5Var3.b == null) {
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
                    if (!sb2.equals(xe5Var3.d)) {
                        xe5Var3.d = sb2;
                        xe5Var3.c = y0f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                    }
                }
            }
            e.a.e();
            return;
        }
        xe5 xe5Var4 = e;
        if (xe5Var4 != null) {
            e = null;
            sj8 sj8Var2 = xe5Var4.a;
            if (sj8Var2 != null) {
                xe5Var4.a = null;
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
        return new ue5(this, launchActivity);
    }

    @Override
    public final void H(View view) {
        ((ue5) view).h();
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
        if (ed5.o5 != null && ed5.p5) {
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
        ue5 ue5Var = this.b;
        if (ue5Var != null) {
            f = ue5Var.n;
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
        ed5 ed5Var = ed5.o5;
        if (ed5Var != null && ed5Var.getWindow() != null) {
            ed5Var.getWindow().getDecorView().setVisibility(0);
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
        ((ue5) view).h();
        ue5 ue5Var = this.b;
        if (ue5Var == view) {
            this.c = ue5Var.n;
            this.b = null;
        }
        ed5 ed5Var = ed5.o5;
        if (ed5Var != null) {
            if (ed5Var.getWindow() != null) {
                ed5Var.getWindow().getDecorView().setVisibility(0);
            }
            ed5Var.i1();
        }
        me5.k(view.getContext());
    }

    @Override
    public final void l0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ka1.a = z;
        this.b = (ue5) view;
        ed5 ed5Var = ed5.o5;
        if (ed5Var != null) {
            ed5Var.h1();
            if (ed5Var.getWindow() != null) {
                ed5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        ue5 ue5Var = this.b;
        if (!ue5Var.w) {
            ue5Var.w = true;
            ue5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            ue5Var.H = ka1.c();
            ue5Var.f.a();
            ue5Var.i(true);
            ol.e3(ue5Var.J, 250L);
        }
        me5.k(view.getContext());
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
