package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class yv9 extends FrameLayout {
    public final krc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final f87 e;
    public final zv9 f;

    public yv9(zv9 zv9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = zv9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new f87(this, (byte) 25);
        setBackgroundColor(-16777216);
        z91 z91Var = new z91(launchActivity);
        addView(z91Var, rxe.c(-1.0f, -1));
        krc krcVar = new krc(launchActivity, false, false, false, false);
        this.a = krcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        jrc jrcVar = krcVar.d;
        jrcVar.setScalingType(scalingType);
        krcVar.b0 = (byte) 0;
        jrcVar.setRotateTextureWithScreen(true);
        jrcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = krcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(krcVar, rxe.c(-1.0f, -1));
        yd2 c = zv9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            z91Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        krc krcVar = this.a;
        krcVar.animate().cancel();
        ViewPropertyAnimator animate = krcVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        vo8.s(animate, f, 200L);
    }
}
