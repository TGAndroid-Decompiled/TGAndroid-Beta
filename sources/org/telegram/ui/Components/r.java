package org.telegram.ui.Components;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class r {
    public rx4 b;
    public rx4 c;
    public rx4 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public long j;
    public final rx4[] a = new rx4[4];
    public float k = 1.0f;
    public final ArrayList l = new ArrayList();
    public final Paint m = new Paint(1);
    Path n = new Path();

    public r() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new rx4(i);
        }
    }

    public final void a(float f) {
        this.g = f;
        float f2 = this.e;
        this.h = (f - f2) / 250.0f;
        this.i = (f - f2) / 120.0f;
    }

    public final void b(int i, boolean z) {
        rx4 rx4Var;
        rx4 rx4Var2 = this.b;
        if (rx4Var2 != null && rx4Var2.i == i) {
            return;
        }
        if (VoIPService.getSharedInstance() == null && this.b == null) {
            this.b = this.d;
            return;
        }
        if (z) {
            rx4Var = this.b;
        } else {
            rx4Var = null;
        }
        this.c = rx4Var;
        this.b = this.a[i];
        if (rx4Var != null) {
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
            bg2 bg2Var = sharedInstance.groupCall;
            if (bg2Var != null) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(sharedInstance.getSelfId());
                if ((groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !dg2.w(14, sharedInstance.getChat())) || sharedInstance.groupCall.b.rtmp_stream) {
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
