package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class xy9 extends FrameLayout {
    public final puc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final ic7 e;
    public final yy9 f;

    public xy9(yy9 yy9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = yy9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new ic7(this, (byte) 24);
        setBackgroundColor(-16777216);
        wa1 wa1Var = new wa1(launchActivity);
        addView(wa1Var, b1f.c(-1.0f, -1));
        puc pucVar = new puc(launchActivity, false, false, false, false);
        this.a = pucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ouc oucVar = pucVar.d;
        oucVar.setScalingType(scalingType);
        pucVar.b0 = (byte) 0;
        oucVar.setRotateTextureWithScreen(true);
        oucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = pucVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(pucVar, b1f.c(-1.0f, -1));
        te2 c = yy9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            wa1Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        puc pucVar = this.a;
        pucVar.animate().cancel();
        ViewPropertyAnimator animate = pucVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zr8.s(animate, f, 200L);
    }
}
