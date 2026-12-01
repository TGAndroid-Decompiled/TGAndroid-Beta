package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class zv9 implements ui8, gr7 {
    public static zv9 w;
    public yi8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public vi8 e;
    public yv9 f;
    public xv9 h;
    public final int r;
    public long s;
    public final wv9 b = new wv9(this);
    public final f87 n = new f87(this, (byte) 24);

    public zv9(int i) {
        this.r = i;
        kr7.f(i).a(this, kr7.v2);
        kr7.f(i).a(this, kr7.A2);
    }

    public static yd2 c() {
        yd2 yd2Var;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            yd2Var = sharedInstance.groupCall;
        } else {
            yd2Var = null;
        }
        if (sharedInstance == null || yd2Var == null || (groupCall = yd2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return yd2Var;
    }

    public static boolean e() {
        yi8 yi8Var;
        zv9 zv9Var = w;
        if (zv9Var != null && (yi8Var = zv9Var.a) != null && yi8Var.g()) {
            return true;
        }
        return false;
    }

    public static void f(Activity activity) {
        zi8 i;
        int i2;
        if (c() != null) {
            zv9 zv9Var = w;
            if (zv9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    i2 = sharedInstance.getAccount();
                } else {
                    i2 = yfc.t0;
                }
                zv9 zv9Var2 = new zv9(i2);
                w = zv9Var2;
                zv9Var = zv9Var2;
            }
            yi8 yi8Var = zv9Var.a;
            if (yi8Var == null || !yi8Var.f()) {
                zv9Var.a = ld3.b().h(zv9Var);
            }
            yi8 yi8Var2 = zv9Var.a;
            if (yi8Var2.c != 0 || (i = yi8Var2.i(activity, null, true)) == null) {
                return;
            }
            vi8 vi8Var = new vi8(i);
            zv9Var.e = vi8Var;
            zv9Var.b.a = vi8Var;
            zv9Var.a();
            zv9Var.s = SystemClock.elapsedRealtime();
            f87 f87Var = zv9Var.n;
            gl.r(f87Var);
            gl.e3(f87Var, 700L);
            jc5 jc5Var = jc5.o5;
            if (jc5Var != null) {
                jc5Var.dismiss();
            }
            uv9 uv9Var = uv9.Q0;
            if (uv9Var != null) {
                uv9Var.dismiss();
            }
            gl.d3(new wj6((byte) 22));
        }
    }

    public static void i(boolean z) {
        int i;
        jc5 jc5Var = jc5.o5;
        int i2 = 0;
        if (jc5Var != null && jc5Var.getWindow() != null) {
            View decorView = jc5Var.getWindow().getDecorView();
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            decorView.setVisibility(i);
        }
        uv9 uv9Var = uv9.Q0;
        if (uv9Var != null && uv9Var.getWindow() != null) {
            View decorView2 = uv9Var.getWindow().getDecorView();
            if (z) {
                i2 = 4;
            }
            decorView2.setVisibility(i2);
        }
    }

    public static void m() {
        int i;
        yd2 c = c();
        zv9 zv9Var = w;
        if (c == null) {
            if (zv9Var != null) {
                w = null;
                int i2 = zv9Var.r;
                kr7.f(i2).n(zv9Var, kr7.v2);
                kr7.f(i2).n(zv9Var, kr7.A2);
                yi8 yi8Var = zv9Var.a;
                if (yi8Var != null) {
                    zv9Var.a = null;
                    yi8Var.h();
                }
                zv9Var.h();
                return;
            }
            return;
        }
        if (zv9Var == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                i = sharedInstance.getAccount();
            } else {
                i = yfc.t0;
            }
            zv9Var = new zv9(i);
            w = zv9Var;
        }
        yi8 yi8Var2 = zv9Var.a;
        if (yi8Var2 == null || !yi8Var2.f()) {
            zv9Var.a = ld3.b().h(zv9Var);
        }
        w.a();
        w.a.e();
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, t3a t3aVar) {
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return new yv9(this, launchActivity);
    }

    @Override
    public final void G(View view) {
        if (view == this.f) {
            i(false);
        }
        yv9 yv9Var = this.f;
        if (view == yv9Var) {
            yv9Var.b = false;
            gl.r(yv9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        yv9 yv9Var2 = (yv9) view;
        yv9Var2.b = false;
        gl.r(yv9Var2.e);
        yv9Var2.a.d.e();
    }

    @Override
    public final void K(View view) {
        i(true);
    }

    @Override
    public final View L() {
        return null;
    }

    @Override
    public final boolean M() {
        if (uv9.Q0 != null && jc5.p5) {
            return true;
        }
        return false;
    }

    @Override
    public final void N(zi8 zi8Var) {
        vi8 vi8Var = new vi8(zi8Var);
        this.e = vi8Var;
        this.b.a = vi8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        f87 f87Var = this.n;
        gl.r(f87Var);
        gl.e3(f87Var, 700L);
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv9.R():int");
    }

    @Override
    public final boolean T() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final pk8 Y() {
        return null;
    }

    public final void a() {
        boolean z;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yd2 c = c();
        boolean z2 = false;
        if (this.b.a == null && this.b.b == null) {
            z = false;
        } else {
            z = true;
        }
        if (z && c != null && !c.f.isEmpty()) {
            zd2 zd2Var = (zd2) c.f.get(0);
            groupCallParticipant = zd2Var.a;
            z2 = zd2Var.b;
        } else {
            groupCallParticipant = null;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = this.c;
        if (groupCallParticipant != groupCallParticipant2 || z2 != this.d) {
            if (groupCallParticipant2 != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null) {
                    sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
                }
                this.c = null;
            }
            if (groupCallParticipant != null && sharedInstance != null && sharedInstance.addExtraRemoteSink(groupCallParticipant, z2, this.b)) {
                this.c = groupCallParticipant;
                this.d = z2;
                StringBuilder sb = new StringBuilder("bound ");
                if (z2) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                sb.append(str);
                String sb2 = sb.toString();
                if (r11.a) {
                    zd4.b("rtmp pip: ".concat(sb2));
                }
            }
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void d0() {
        this.a = null;
        if (this.f != null) {
            i(false);
        }
        h();
        gl.d3(new wj6((byte) 22));
        gl.d3(new wj6((byte) 21));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.v2 || i == kr7.A2) {
            a();
            yv9 yv9Var = this.f;
            if (yv9Var != null) {
                yv9Var.a();
            }
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0(View view) {
        yv9 yv9Var = (yv9) view;
        this.f = yv9Var;
        if (!yv9Var.b) {
            yv9Var.b = true;
            gl.e3(yv9Var.e, 500L);
        }
        yv9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        gl.r(this.n);
        xv9 xv9Var = this.h;
        if (xv9Var != null) {
            xv9Var.a.K();
            VideoFrame videoFrame = xv9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                xv9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        vi8 vi8Var = this.e;
        if (vi8Var != null) {
            vi8Var.a();
            this.e = null;
        }
        if (this.c != null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l(View view) {
        i(false);
        yv9 yv9Var = this.f;
        if (view == yv9Var) {
            yv9Var.b = false;
            gl.r(yv9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override
    public final void m0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance != null && launchActivity != null && c() != null) {
            if (jc5.o5 == null && uv9.Q0 == null) {
                jc5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
            }
            if (this.a != null) {
                vi8 vi8Var = this.e;
                this.e = null;
                this.b.a = null;
                this.a.a(new vv9(this, vi8Var, (byte) 0));
                gl.d3(new wj6((byte) 22));
                return;
            }
            return;
        }
        yi8 yi8Var = this.a;
        if (yi8Var != null) {
            yi8Var.b();
        }
    }

    @Override
    public final int n0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv9.n0():int");
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final int p() {
        return 10;
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        vi8 vi8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (vi8Var != null) {
            vi8Var.a();
        }
        surfaceTexture.release();
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
