package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class yj4 extends qla {
    public final byte m0;
    public final sd9 n0;

    public yj4(zj4 zj4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = zj4Var;
    }

    @Override
    public final boolean d(e97 e97Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        sd9 sd9Var = this.n0;
        switch (b) {
            case 0:
                ek4 ek4Var = ((zj4) sd9Var).w;
                if (!e97.R4(e97Var.k) && !e97Var.h4()) {
                    if (!e97Var.J3()) {
                        return false;
                    }
                    String str = ek4Var.R;
                    long j = ek4Var.F;
                    long j2 = ek4Var.I;
                    xs6 xs6Var = new xs6(str, j, j2, j2, ek4Var.E);
                    xs6Var.g = ek4Var.O;
                    xs6Var.h = ek4Var.w;
                    xs6Var.f = ek4Var.P;
                    xs6Var.i = ek4Var.K;
                    return MediaController.z().q0(ek4Var.f, e97Var, 0L, true, xs6Var, 0L);
                }
                boolean V = MediaController.z().V(e97Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = ek4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                yoa yoaVar = (yoa) sd9Var;
                if (!e97.R4(e97Var.k) && !e97Var.h4()) {
                    if (!e97Var.J3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = yoaVar.d;
                    bqa bqaVar = yoaVar.w;
                    long j3 = bqaVar.f1;
                    playlistTopicId = bqaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, e97Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(e97Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = yoaVar.d;
                }
                z3.u0(arrayList, false);
                if (e97Var.h4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                opa opaVar = (opa) sd9Var;
                byte b2 = opaVar.d;
                bqa bqaVar2 = opaVar.f;
                if (!e97.R4(e97Var.k) && !e97Var.h4()) {
                    if (!e97Var.J3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = bqaVar2.w1[b2].a;
                    long j4 = bqaVar2.f1;
                    playlistTopicId2 = bqaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, e97Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(e97Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = bqaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public yj4(sd9 sd9Var, Context context, hvb hvbVar, byte b) {
        super(0, hvbVar, context);
        this.m0 = b;
        this.n0 = sd9Var;
    }
}
