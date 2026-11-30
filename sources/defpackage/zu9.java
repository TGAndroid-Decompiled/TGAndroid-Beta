package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public final class zu9 extends FrameLayout {
    public final kqc a;
    public boolean b;
    public boolean c;
    public final long d;
    public final wk7 e;
    public final av9 f;

    public zu9(av9 av9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = av9Var;
        this.c = true;
        this.d = SystemClock.elapsedRealtime();
        this.e = new wk7(this, (byte) 23);
        setBackgroundColor(-16777216);
        n91 n91Var = new n91(launchActivity);
        addView(n91Var, rwe.c(-1.0f, -1));
        kqc kqcVar = new kqc(launchActivity, false, false, false, false);
        this.a = kqcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        jqc jqcVar = kqcVar.d;
        jqcVar.setScalingType(scalingType);
        kqcVar.b0 = (byte) 0;
        jqcVar.setRotateTextureWithScreen(true);
        jqcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
        View view = kqcVar.h;
        if (view != null) {
            view.setVisibility(8);
        }
        addView(kqcVar, rwe.c(-1.0f, -1));
        ed2 c = av9.c();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (c != null && sharedInstance != null && sharedInstance.getChat() != null) {
            sharedInstance.getAccount();
            n91Var.a(sharedInstance.getChat());
        }
    }

    public final void a() {
        float f;
        boolean a = this.f.b.a(this.d);
        if (this.c == a) {
            return;
        }
        this.c = a;
        kqc kqcVar = this.a;
        kqcVar.animate().cancel();
        ViewPropertyAnimator animate = kqcVar.animate();
        if (a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        tn8.s(animate, f, 200L);
    }
}
