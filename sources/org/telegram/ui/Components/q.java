package org.telegram.ui.Components;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class q {
    public zs4 b;
    public zs4 c;
    public zs4 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public long j;
    public final zs4[] a = new zs4[4];
    public float k = 1.0f;
    public final ArrayList l = new ArrayList();
    public final Paint m = new Paint(1);
    Path n = new Path();

    public q() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new zs4(i);
        }
    }

    public final void a(float f) {
        this.g = f;
        float f2 = this.e;
        this.h = (f - f2) / 250.0f;
        this.i = (f - f2) / 120.0f;
    }

    public final void b(int i, boolean z) {
        zs4 zs4Var;
        zs4 zs4Var2 = this.b;
        if (zs4Var2 != null && zs4Var2.i == i) {
            return;
        }
        if (VoIPService.getSharedInstance() == null && this.b == null) {
            this.b = this.d;
            return;
        }
        if (z) {
            zs4Var = this.b;
        } else {
            zs4Var = null;
        }
        this.c = zs4Var;
        this.b = this.a[i];
        if (zs4Var != null) {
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
            le2 le2Var = sharedInstance.groupCall;
            if (le2Var != null) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                if ((groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, sharedInstance.getChat())) || sharedInstance.groupCall.b.rtmp_stream) {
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
