package org.telegram.ui.Components;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
public final class r {
    public qu4 b;
    public qu4 c;
    public qu4 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public long j;
    public final qu4[] a = new qu4[4];
    public float k = 1.0f;
    public final ArrayList l = new ArrayList();
    public final Paint m = new Paint(1);
    Path n = new Path();

    public r() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new qu4(i);
        }
    }

    public final void a(float f) {
        this.g = f;
        float f2 = this.e;
        this.h = (f - f2) / 250.0f;
        this.i = (f - f2) / 120.0f;
    }

    public final void b(int i, boolean z) {
        qu4 qu4Var;
        qu4 qu4Var2 = this.b;
        if (qu4Var2 != null && qu4Var2.i == i) {
            return;
        }
        if (VoIPService.getSharedInstance() == null && this.b == null) {
            this.b = this.d;
            return;
        }
        if (z) {
            qu4Var = this.b;
        } else {
            qu4Var = null;
        }
        this.c = qu4Var;
        this.b = this.a[i];
        if (qu4Var != null) {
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
            oe2 oe2Var = sharedInstance.groupCall;
            if (oe2Var != null) {
                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                if ((u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, sharedInstance.getChat())) || sharedInstance.groupCall.b.rtmp_stream) {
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
