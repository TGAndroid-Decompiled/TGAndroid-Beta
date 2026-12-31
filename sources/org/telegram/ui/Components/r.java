package org.telegram.ui.Components;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
public final class r {
    public cs4 b;
    public cs4 c;
    public cs4 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public long j;
    public final cs4[] a = new cs4[4];
    public float k = 1.0f;
    public final ArrayList l = new ArrayList();
    public final Paint m = new Paint(1);
    Path n = new Path();

    public r() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new cs4(i);
        }
    }

    public final void a(float f) {
        this.g = f;
        float f2 = this.e;
        this.h = (f - f2) / 250.0f;
        this.i = (f - f2) / 120.0f;
    }

    public final void b(int i, boolean z) {
        cs4 cs4Var;
        cs4 cs4Var2 = this.b;
        if (cs4Var2 != null && cs4Var2.i == i) {
            return;
        }
        if (VoIPService.getSharedInstance() == null && this.b == null) {
            this.b = this.d;
            return;
        }
        if (z) {
            cs4Var = this.b;
        } else {
            cs4Var = null;
        }
        this.c = cs4Var;
        this.b = this.a[i];
        if (cs4Var != null) {
            this.k = 0.0f;
        } else {
            this.k = 1.0f;
        }
    }

    public final void c(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int callState = sharedInstance.getCallState();
            if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                b(2, z);
                return;
            }
            ed2 ed2Var = sharedInstance.groupCall;
            if (ed2Var != null) {
                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                if ((xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, sharedInstance.getChat())) || sharedInstance.groupCall.b.rtmp_stream) {
                    sharedInstance.setMicMute(true, false, false);
                    b(3, z);
                    return;
                }
                b(sharedInstance.isMicMute() ? 1 : 0, z);
                return;
            }
            b(sharedInstance.isMicMute() ? 1 : 0, z);
        }
    }
}
